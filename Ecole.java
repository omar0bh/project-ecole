package program_tp2;
import java.util.*;
public class Ecole {
  List<Eleve> LS=new ArrayList<Eleve>();
 
  void Ajouter(Eleve E)
  {
      LS.add(E);
  }
  
  void modifier(int N, float My)
  {
      try
      {
      for(int i=0;i<LS.size();i++)
          if(LS.get(i).getNum()==N)
              LS.get(i).setMoy(My);
      }
      catch(TestMoy ex)
      {
          System.out.println(ex.getMessage());
      }
  }
  
  void Supprimer(int N)
  {
      for(int i=0;i<LS.size();i++)
          if(LS.get(i).getNum()==N)
          {
              LS.remove(i);
              break;
          }
  }
  
 void Liste_Admis()
 {
      for(int i=0;i<LS.size();i++)
          if(LS.get(i).getMoy()>=10)
              LS.get(i).Afficher();
              
 }
 void Liste_Section(String SC)
 {
     for(int i=0;i<LS.size();i++)
          if(LS.get(i).getSection().equals(SC))
               LS.get(i).Afficher();
 }
}
