package examples;

import java.sql.DriverManager;
import java.sql.SQLException;

/*-------------------------------------------------------------------
	[環境構築クエリ]
	
	USE example db;
	
	DROP TABLE user;
	
	CREATE TABLE IF NOT EXISTS user(
		id INT AUTO_INCREMENT,
		name VARCHAR(60) NOT NULL,
		age INT NOT NULL,
		isMale TINYINT(1) NOT NULL,
		
		PRIMARY KEY(id) 
	);
	
	INSERT INTO user(name, age, isMale) VALUES ('南部', 23, 1);
	INSERT INTO user(name, age, isMale) VALUES ('有坂', 23, 1);
	INSERT INTO user(name, age, isMale) VALUES ('豊和', 23, 1);
	
	+----+------+-----+--------+
	| id | name | age | isMale |
	+----+------+-----+--------+
	|  1 | 南部 |  23 |      1 |
	|  2 | 有坂 |  23 |      1 |
	|  3 | 豊和 |  23 |      1 |
	+----+------+-----+--------+
-------------------------------------------------------------------*/
public class PrepareStatement使用例 {

	public static void main(String[] args) {
		var connStr = "jdbc:mysql://localhost:3306/example_db?serverTimezone=Asia/Tokyo&characterEncoding=UTF-8";
		var user = "root";
		var password = "";

		// 以下のような
		try (var conn = DriverManager.getConnection(connStr, user, password)) {
			var query = "SELECT name, age, isMale FROM user";

			try (var pstmt = conn.prepareStatement(query);
				 var result = pstmt.executeQuery()) 
			{ // 特にここがパターン1だと非常に読みずらくなる

				while (result.next()) 
				{
					var name = result.getString("name");
					var age = result.getInt("age");
					var isMale = result.getBoolean("isMale");
					System.out.println(
						"name=" + name +
						"|age=" + age +
						"|isMale=" + (isMale ? "Male" : "Female")
					);
				}
			}
		} catch (SQLException e) {
			System.out.println("想定外のエラー:" + e.getMessage());
		}
	}
}
