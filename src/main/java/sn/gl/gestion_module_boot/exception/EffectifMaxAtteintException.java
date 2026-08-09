package sn.gl.gestion_module_boot.exception;

// Exception metier : une classe a deja atteint son quota de modules.
public class EffectifMaxAtteintException extends RuntimeException {
    public EffectifMaxAtteintException(String message) {
        super(message);
    }
}
