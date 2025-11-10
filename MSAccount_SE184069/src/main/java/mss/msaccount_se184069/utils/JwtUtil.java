package mss.msaccount_se184069.utils;

import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.JWSSigner;
import com.nimbusds.jose.JWSVerifier;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.RequiredArgsConstructor;
import mss.msaccount_se184069.pojos.SystemAccounts;
import mss.msaccount_se184069.repositories.SystemAccountRepository;
import org.springframework.stereotype.Component;

import java.text.ParseException;
import java.util.Base64;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JwtUtil {

    private static final String SECRET = "1pBIU3yviUTaebjpt2O1uw5YGAWqxolZz73MhkYsOKI7MVNqPoQYa7nwTiTfNZ/4JwBzexgUEBFXH3tlEuTF+A==";
    private static final long EXPIRATION_TIME = 1000 * 60 * 60;
    private final SystemAccountRepository systemAccountRepository;

    public String generateToken(String email, int role) {
        SystemAccounts accounts = systemAccountRepository.findByEmail(email);
        if(accounts == null) {
            throw new RuntimeException("Account not found");
        }

        try {
            JWTClaimsSet claims = new JWTClaimsSet.Builder()
                    .subject(email)
                    .claim("accountId", accounts.getId())
                    .claim("role", String.valueOf(role))
                    .expirationTime(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                    .issueTime(new Date())
                    .build();

            byte[] keyBytes = Base64.getDecoder().decode(SECRET);
            JWSSigner signer = new MACSigner(keyBytes);

            SignedJWT signedJWT = new SignedJWT(
                    new JWSHeader(JWSAlgorithm.HS256),
                    claims
            );

            signedJWT.sign(signer);

            return signedJWT.serialize();
        } catch (Exception e) {
            throw new RuntimeException("Error generating token", e);
        }
    }

    public static boolean validateToken(String token) {
        try {
            SignedJWT signedJWT = SignedJWT.parse(token);
            JWSVerifier verifier = new MACVerifier(SECRET.getBytes());
            return signedJWT.verify(verifier) && !isTokenExpired(signedJWT);
        } catch (Exception e) {
            return false;
        }
    }

    private static boolean isTokenExpired(SignedJWT signedJWT) throws ParseException {
        Date expiration = signedJWT.getJWTClaimsSet().getExpirationTime();
        return expiration.before(new Date());
    }

}


