package in.keen.main;

import java.util.List;
import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;

import in.keen.DAO.UserDAO;
import in.keen.entity.User;
import in.keen.resources.SpringConfigFile;

public class App {
	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			UserDAO dao = new UserDAO();
			System.out.println("WELCOME! Which operation would you like to perform :");
			System.out.println(
					"Press 1 for Insertion, 2 for Updation, 3 for Deletion ,4 for viewing a id and 5 for all data");
			int op = sc.nextInt();
			sc.nextLine();

			if (op == 1) {
				System.out.println("You have chosen to insert data :");
				System.out.print("Name :");
				String name = sc.nextLine();
				System.out.print("Email :");
				String email = sc.nextLine();
				System.out.print("Password :");
				String password = sc.nextLine();
				System.out.print("City :");
				String city = sc.nextLine();

				User user = new User();
				user.setName(name);
				user.setEmail(email);
				user.setPassword(password);
				user.setCity(city);

				int insert = dao.insert(user);

				if (insert > 0) {
					System.out.print("Insertion succesfull!");
				} else {
					System.out.print("Insertion failed!");
				}
			} else if (op == 2) {
				System.out.println("You have chosen to update data!");
				System.out.print("Enter id you want to update :");
				int id = sc.nextInt();
				sc.nextLine();

				User existingUser = dao.getUserById(id);

				if (existingUser != null) {
					System.out.println("Current Name : " + existingUser.getName());
					System.out.print("Enter new Name (or press enter to skip ) :");
					String newName = sc.nextLine();
					if (!newName.isEmpty())
						existingUser.setName(newName);

					System.out.println("Current Email : " + existingUser.getEmail());
					System.out.print("Enter new Email (or press enter to skip ) :");
					String newEmail = sc.nextLine();
					if (!newEmail.isEmpty())
						existingUser.setEmail(newEmail);

					System.out.println("Current Password : " + existingUser.getPassword());
					System.out.print("Enter new Password (or press enter to skip ) :");
					String newPassword = sc.nextLine();
					if (!newPassword.isEmpty())
						existingUser.setPassword(newPassword);

					System.out.println("Current City : " + existingUser.getCity());
					System.out.print("Enter new City (or press enter to skip ) :");
					String newCity = sc.nextLine();
					if (!newCity.isEmpty())
						existingUser.setCity(newCity);

					int update = dao.update(existingUser);
					if (update > 0) {
						System.out.print("Updation Succesfull!");
					} else {
						System.out.print("Updation Failed!");
					}

				} else {
					System.out.print("The given id does not exist!");
				}

			} else if (op == 3) {
				System.out.println("You have chosen to delete data!");
				System.out.print("Enter id :");
				int id = sc.nextInt();
				
				int delete = dao.delete(id);
				
				if(delete > 0) {
					System.out.print("Deleted!");
				}else {
					System.out.print("Not deleted!");
				}

			} else if (op == 4) {
				System.out.println("You have chosen to view data!");
				System.out.print("Enter id: ");
				int id = sc.nextInt();
				
				User user = dao.getUserById(id);
				if(user != null) {
				System.out.println("Name : " + user.getName());
				System.out.println("Email : " + user.getEmail());
				System.out.println("Password : " + user.getPassword());
				System.out.println("City :" + user.getCity());
				}else {
					System.out.print("Id does not exist!");
				}
			} else if (op == 5) {
				System.out.println("You have chosen to view all data!");
				
				List<User> list = dao.getAllUsers();
				
				if(list != null && !list.isEmpty()) {
					for(User u : list) {
						System.out.println("ID : " + u.getId());
						System.out.println("Name :" + u.getName());
						System.out.println("Email :" + u.getEmail());
						System.out.println("Password : " + u.getPassword());
						System.out.println("City : " + u.getCity());
						System.out.println("---------------------------------");
					}
				}

			} else {
				System.out.print("Choose a valid option");
			}
		}
	}
}
