package Junit;
import java.util.Map;
import java.util.HashMap;

class Data{
	private String userName ;
	private String Name ;
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public Data(String userName, String name) {
		super();
		this.userName = userName;
		Name = name;
	}
}

class Database{
	private static Map<Integer,Data> DB = new HashMap<>();
	private static int count = 0;
	public static Map<Integer, Data> getDB() {
		return DB;
	}
	public static int getCount() {
		return count;
	}
	public static void setCount(int count) {
		Database.count = count;
	}
	
}

public class JUnitTask7Code {
	private Map<Integer,Data> DB = new HashMap<>();
	public void connect(){
		this.DB = Database.getDB();
	}
	
	public void disconnect(){
		this.DB = null;
	}
	public void insert(String userName, String name) {
		DB.put(Database.getCount()+1 , new Data(userName ,name));
		Database.setCount(Database.getCount()+1);
	}
	public String fetch(String userName) {
		for(Integer i : DB.keySet()) {
			if(DB.get(i).getUserName() == userName ) {
				return DB.get(i).getName();
			}
		}
		return null ;
	}
	
}
