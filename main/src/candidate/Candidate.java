package candidate;
//ude privet ; tostring 4&5
public class Candidate {
  private String surname  ;
  private String fname  ;
  private char  gender ;
  private int id  ;
   private static int com = 0;
  public Candidate() {
	com++;
  }
  public Candidate(String surname, String fname, char gender, int id) {
	
	this.surname = surname;
	this.fname = fname;
	this.gender = gender;
	this.id = id;
	com++;
  }
  public Candidate(int id) {
	
	this.id = id;
	com++;
  }
  @Override
  public String toString() {
	return gender+ " "+ surname +","+fname + "belong to list = " +id;
  }
  public boolean memlist(Candidate other) {
	    if (this.id == other.id) {
	        return true;
	    } else {
	        return false;
	    }}}
	
