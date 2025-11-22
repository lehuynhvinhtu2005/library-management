package app;

public class Member {
    private String name;
    private String memberId;
    private String phone;

    public Member(String name, String memberId, String phone){
        this.name = name;
        this.memberId = memberId;
        this.phone = phone;
    }

    public String getName(){ return name; }
    public String getMemberId(){ return memberId; }
    public String getPhone(){ return phone; }

    @Override
    public String toString(){
        return name + "|" + memberId + "|" + phone;
    }

    public static Member fromString(String line){
        String[] p = line.split("\\|");
        if(p.length < 3) return null;
        return new Member(p[0], p[1], p[2]);
    }
}
