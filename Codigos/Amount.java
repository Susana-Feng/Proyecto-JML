/*
 * This assignment is based on Erik Poll's assignment (Radboud University, Nijmegen).
 */

/* OpenJML exercise

   Objects of this class represent euro amounts. For example, an Amount 
   object with
     euros == 1
     cents == 55
   represents 1.55 euro. 

   Specify the class with JML and check it OpenJML.  

   NB there may be errors in the code that you have to fix to stop 
   OpenJML from complaining, as these complaints of OpenJML 
   point to real bugs in the code. But keep changes to the code to
   a minimum of what is strictly needed. 
   Mark any changes you have made in the code with a comment,
   eg to indicate that you replaced <= by <.

   You should add enough annotations to stop OpenJML complaining,
   but you should ALSO specify invariants discussed below:

   1) We do not want to represent 1.55 euro as an object with
         euro  == 0
         cents == 155
      (Note that the "equals" method will not be correct if we allow 
       this.)
      Specify an invariant that rules this out.

   2) We do not want to represent 1.55 euro as an object with
         euros =  2
         cents =  -45
      Specify one (or more) invariant(s) that rule this out. But note that
      we DO want to allow negative amounts, otherwise the method negate 
      can't be allowed.
      It may be useful to use the JML notation ==> (for implication) in 
      your invariants.

   While developing your specs, it may be useful to use the keywords
      assert
   to add additional assertions in source code, to find out what 
   OpenJML can - or cannot - prove at a given program point.

*/

//@ nullable_by_default                      // Do not remove this annotation
public class Amount{

    //@ spec_public
    private int cents;
    //@ spec_public
    private int euros;

    //@ public invariant -100 < cents < 100;
    //@ public invariant euros > 0 ==> cents >= 0;
    //@ public invariant euros < 0 ==> cents <= 0;

    //@ requires -100 < cents < 100;
    //@ requires euros > 0 ==> cents >= 0;
    //@ requires euros < 0 ==> cents <= 0;
    //@ ensures this.euros == euros;
    //@ ensures this.cents == cents;
    //@ pure
    public Amount(int euros, int cents){
        this.euros = euros;
        this.cents = cents;
    }
    
    //@ requires cents > Integer.MIN_VALUE;
    //@ requires euros > Integer.MIN_VALUE;
    //@ ensures \result != null;
    //@ ensures \result.euros == -euros;
    //@ ensures \result.cents == -cents;
    //@ pure
    public Amount negate(){
        return new Amount(-euros,-cents);   // CAMBIO: el constructor de Amount especifica que primero van los euros y luego los centavos
    }

    //@ requires a != null;
    //@ requires a.cents > Integer.MIN_VALUE;
    //@ requires a.euros > Integer.MIN_VALUE;
    //@ ensures a != null;
    public Amount subtract(Amount a){
        return(a.negate());
    }

    //@ requires a != null ;
    //@ requires a.euros + euros <= Integer.MAX_VALUE;
    //@ requires a.euros + euros >= Integer.MIN_VALUE;
    //@ requires a.cents + cents <= Integer.MAX_VALUE;
    //@ requires a.cents + cents >= Integer.MIN_VALUE;
    //@ requires a.euros + euros + 1 <= Integer.MAX_VALUE; 
    //@ requires a.euros + euros - 1 >= Integer.MIN_VALUE; 
    //@ ensures \result != null;
    public Amount add(Amount a){
        
        int new_euros = euros + a.euros;
        int new_cents = cents + a.cents; 
        if (new_cents <= -100) {    // CAMBIO: pasa de "<" -> "<=", porque los centavos no pueden ser mayores de -100 por lo que hay que incluirlo para formatearlo
            //@ assert new_cents <= -100;  
            new_cents = new_cents + 100;
            new_euros = new_euros - 1;
        } 
        if (new_cents >= 100) {     // CAMBIO: pasa de ">" -> ">=", porque los centavos no pueden ser mayores de 100 por lo que hay que incluirlo para formatearlo
            //@ assert new_cents >= 100;  
            new_cents = new_cents - 100;
            new_euros = new_euros + 1; // CAMBIO: los new_euros deben ser sumados no restados entonces antes: new_euros = new_euros - 1; VS después: new_euros = new_euros + 1;
        } 
        if (new_cents < 0 && new_euros > 0) { 
            //@ assert new_cents < 0 &&  new_euros > 0;
            new_cents = new_cents + 100; 
            new_euros = new_euros - 1;
        } 
        if (new_cents > 0 && new_euros < 0) { // CAMBIO: los new_cents y new_euros no deberían poder ser cero porque sino se le puede atribuir un núm que no es entonces antes: new_cents >= 0 && new_euros <= 0 VS después: new_cents > 0 && new_euros < 0
            //@ assert new_cents > 0 && new_euros < 0;
            new_cents = new_cents - 100; 
            new_euros = new_euros + 1;
        }
        
        return new Amount(new_euros,new_cents);
    }

    //@ requires a!= null;
    //@ also
    //@ requires a == null;
    //@ ensures \result == false;
    public boolean equal(Amount a) {
        if (a==null) return false;
        else return (euros == a.euros && cents == a.cents);
    }

}