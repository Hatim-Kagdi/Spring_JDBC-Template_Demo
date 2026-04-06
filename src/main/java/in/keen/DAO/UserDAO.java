package in.keen.DAO;

import java.util.List;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import in.keen.Mapper.UserRowMapper;
import in.keen.entity.User;
import in.keen.resources.SpringConfigFile;

public class UserDAO {
	private ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfigFile.class);
	private JdbcTemplate jdbcTemplate = context.getBean(JdbcTemplate.class);

	public int insert(User user) {
		String query = "INSERT INTO mvctable (name, email, password, city) VALUES (?,?,?,?)";
		int insert = jdbcTemplate.update(query, user.getName(), user.getEmail(), user.getPassword(), user.getCity());
		return insert;
	}

	public User getUserById(int id) {
		String query = "SELECT * FROM mvctable WHERE id = ?";
		User user = jdbcTemplate.queryForObject(query, new UserRowMapper(), id);
		return user;
	}
	
	public int update(User user) {
		String query = "UPDATE mvctable SET name = ?,email =?, password = ?, city = ? WHERE id = ?";
		int update = jdbcTemplate.update(query, user.getName(), user.getEmail(), user.getPassword(), user.getCity(), user.getId());
		return update;
	}
	
	public int delete(int id) {
		String query = "DELETE FROM mvctable WHERE id = ?";
		int delete = jdbcTemplate.update(query , id);
		return delete;
	}
	
	public List<User> getAllUsers(){
		String query = "SELECT * FROM mvctable";
		List<User> list = jdbcTemplate.query(query, new UserRowMapper());
		return list;
	}
}
