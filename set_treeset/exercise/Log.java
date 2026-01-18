package set_treeset.exercise;

import java.util.Date;
import java.util.Objects;

/**
 *
 * @author rdam1
 */
public class Log {
    private String username;
    private Date accessTime;

    public Log(String username, Date accessTime) {
        this.username = username;
        this.accessTime = accessTime;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setAccessTime(Date accessTime) {
        this.accessTime = accessTime;
    }

    public String getUsername() {
        return username;
    }

    public Date getAccessTime() {
        return accessTime;
    }

	@Override
	public int hashCode() {
		return Objects.hash(username);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Log other = (Log) obj;
		return Objects.equals(username, other.username);
	}  
}
