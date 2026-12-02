package examples;

import java.sql.SQLException;
import java.sql.DriverManager;

/*-------------------------------------------------------------------
[環境構築クエリ]

CREATE DATABASE IF NOT EXISTS example_db;
USE example_db;

DROP TABLE IF EXISTS user;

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

public class 安全なInsertの例 {
	public static void main(String[] args) {
		var connStr = "jdbc:mysql://localhost:3306/example_db?serverTimezone=Asia/Tokyo&characterEncoding=UTF-8";
		var user = "root";
		var password = "";
		
		var query = """
			INSERT INTO user(name, age, isMale) VALUES (?, ?, ?);
		""";
		
		try(var conn = DriverManager.getConnection(connStr, user, password);
			var stmt = conn.prepareStatement(query)) {
			
			stmt.setString(1, "円空"); //一番目のプレースホルダーへ流し込み
			stmt.setInt(2, 30); //二番目のプレースホルダーへ流し込み
			stmt.setBoolean(3, true); //三番目のプレースホルダーへ流し込み
			
			// INSERT 実行（追加された行数が返る）
            var result = stmt.executeUpdate();
            System.out.println(result);
		}catch(SQLException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("正常終了");
	}
}
