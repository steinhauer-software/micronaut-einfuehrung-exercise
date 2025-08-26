package software.steinhauer.schulung.micronaut;

import io.micronaut.core.annotation.NonNull;
import io.micronaut.core.annotation.Nullable;
import io.micronaut.http.HttpRequest;
import io.micronaut.security.authentication.AuthenticationFailureReason;
import io.micronaut.security.authentication.AuthenticationRequest;
import io.micronaut.security.authentication.AuthenticationResponse;
import io.micronaut.security.authentication.provider.HttpRequestAuthenticationProvider;
import jakarta.inject.Singleton;
import io.micronaut.context.annotation.Value;

import java.util.List;

/**
 * Demo only: do not store plaintext passwords in production.
 * Uses application.yml properties instead of hardcoded values.
 */
@Singleton
public class BasicAuthProvider implements HttpRequestAuthenticationProvider<Object> {

    private final String cfgUser;
    private final String cfgPassword;
    private final List<String> cfgRoles;

    public BasicAuthProvider(
            @Value("${app.auth.user}") String cfgUser,
            @Value("${app.auth.password}") String cfgPassword,
            @Value("${app.auth.roles:ROLE_USER}") List<String> cfgRoles
    ) {
        this.cfgUser = cfgUser;
        this.cfgPassword = cfgPassword;
        this.cfgRoles = cfgRoles;
    }

    @Override
    public AuthenticationResponse authenticate(
            @Nullable HttpRequest<Object> httpRequest,
            @NonNull AuthenticationRequest<String, String> authRequest
    ) {
        String username = authRequest.getIdentity();
        String password = authRequest.getSecret();

        if (cfgUser.equals(username) && cfgPassword.equals(password)) {
            return AuthenticationResponse.success(username, cfgRoles);
        }
        return AuthenticationResponse.failure(AuthenticationFailureReason.CREDENTIALS_DO_NOT_MATCH);
    }
}
