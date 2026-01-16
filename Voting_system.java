import java.util.*;

public class Voting_system{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        
        ArrayList <String> candidates= new ArrayList<>(Arrays.asList("Saliya","Yasir","Alfiza"));
        HashMap <String ,Integer> votes=new HashMap<>();
        for(String candidate: candidates){
            votes.put(candidate,0);
        }
        HashSet <String> voters=new HashSet<>();
        System.out.println("Welcome to my voting system!!");
        Boolean VotingOpen=true;
        while(VotingOpen){
            System.out.println("Enter voter id(Or type Exit to finish program): ");
            String VoterId=sc.next();
            if(VoterId.equals("Exit")){
                VotingOpen=false;
                break;
            }
            if(voters.contains(VoterId)){
                System.out.println("You have already voted");
                continue;
            }
            System.out.println("Hello,please cast your vote: ");
            for(int i=0;i<candidates.size();i++){
                System.out.println((i+1)+"."+candidates.get(i));
            }
            System.out.println("Enter your choice(1-candidate.size): ");
            int choice=sc.nextInt();
            if(choice < 1 || choice > candidates.size()){
                System.out.println("Invalid choice,try again");
                continue;
            }
            String selectedCandidate=candidates.get(choice-1);   
            votes.put(selectedCandidate,votes.get(selectedCandidate)+1);
            voters.add(VoterId);
            System.out.println("Thank You For Voting");
        }
        // for result declaration...
        System.out.println("---Voting Results---");
        int maxVotes=0;
        for( String candidate: candidates){
            int voteCount=votes.get(candidate);
            System.out.println(candidate +":"+voteCount+"votes");
            if(voteCount>maxVotes){
                maxVotes=voteCount;
            }
        }
        ArrayList <String> winnerlist=new ArrayList<>();
        for(String candidate:candidates){
            if(votes.get(candidate)==maxVotes){
                winnerlist.add(candidate);
            }
        }
        if(winnerlist.size()==1){
            System.out.println("Winner: "+winnerlist.get(0));
        }else{
            System.out.println("It's a tie between: " + String.join(", ", winnerlist));
        }
        sc.close();
       }
}

