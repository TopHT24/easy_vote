package vote.auth;

public interface StrategieAuth {

    public Role check(String code);
}