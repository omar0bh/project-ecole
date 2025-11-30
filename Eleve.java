package program_tp2;

public class Eleve {
    
 private  int  Num;
 private String Nom;
 private String Section;
 private float Moy; 
 static int nb;
 Eleve ()
 {
     
 }
 Eleve(String NM, String SC, float MY) throws TestMoy
 {
     nb=nb+1;
     Num=nb;
     Nom=NM;
     Section=SC;
     if (MY>=0&&MY<=20)
             Moy=MY;
     else
         throw new TestMoy("ERREUR!!! La moyenne  comprise entre 0 et 20");
  }
 
 void Afficher()
 {
       System.out.println("Numero: "+Num);
       System.out.println("Nom: "+Nom);
       System.out.println("Section: "+Section);
       System.out.println("Moyenne: "+Moy);
 }
 
 int getNum()
 {
     return Num;
 }
  String getNom()
 {
     return Nom;
 }
  String getSection()
 {
     return Section;
 }
  float getMoy()
 {
     return Moy;
 }
void setNom(String nm)
{
    Nom=nm;
}
void setSection(String sc)
{
    Section=sc;
}

void setMoy(float my) throws TestMoy
{
     if (my>=0&&my<=20)
             Moy=my;
     else
         throw new TestMoy("ERREUR!!! La moyenne  comprise entre 0 et 20");
}

        
}
