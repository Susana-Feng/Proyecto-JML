/* OpenJML Exercise:

   This class implements a Bag of integers, using an array.
   JML specs added; every change to the executable code is marked "CAMBIO".
*/

//@ nullable_by_default                      // Do not remove this annotation
class Bag {

    int[] contents;
    int n;

    //@ invariant contents != null;
    //@ invariant 0 <= n && n <= contents.length;

    //@ requires input != null;
    //@ assignable \nothing;
    //@ ensures n == input.length;
    Bag(int[] input) {
        n = input.length;
        contents = new int[n];
        arraycopy(input, 0, contents, 0, n);
    }

    //@ assignable \nothing;
    //@ ensures n == 0;
    Bag() {
        n = 0;
        contents = new int[0];
    }

    //@ assignable n, contents[*];
    //@ ensures n <= \old(n);
    //@ ensures n >= \old(n) - 1;
    void removeOnce(int elt) {
        //@ maintaining 0 <= i && i <= n;
        //@ maintaining n == \old(n);
        //@ maintaining \forall int k; 0 <= k && k < i; contents[k] != elt;
        //@ loop_modifies i, n, contents[*];
        //@ decreases n - i;
        for (int i = 0; i < n; i++) {   // CAMBIO: era i <= n
            //@ assert 0 <= i && i < contents.length;
            if (contents[i] == elt) {
                //@ assert n > 0;
                n--;
                contents[i] = contents[n];
                return;
            }
        }
    }

    //@ assignable n, contents[*];
    //@ ensures n <= \old(n);
    //@ ensures \forall int k; 0 <= k && k < n; contents[k] != elt;
    void removeAll(int elt) {
        //@ maintaining -1 <= i && i < n;
        //@ maintaining 0 <= n && n <= contents.length;
        //@ maintaining n <= \old(n);
        //@ maintaining \forall int k; i < k && k < n; contents[k] != elt;
        //@ loop_modifies i, n, contents[*];
        //@ decreases i + 1;
        for (int i = n - 1; i >= 0; i--) {   // CAMBIO: era "for (i = 0; i <= n; i++)"; se recorre hacia atrás para no saltarse el elemento traído desde contents[n]
            //@ assert i < contents.length;
            if (contents[i] == elt) {
                //@ assert n > 0;
                n--;
                contents[i] = contents[n];
            }
        }
    }

    //@ ensures 0 <= \result && \result <= n;
    //@ pure
    int getCount(int elt) {
        int count = 0;
        //@ maintaining 0 <= i && i <= n;
        //@ maintaining 0 <= count && count <= i;
        //@ loop_modifies i, count;
        //@ decreases n - i;
        for (int i = 0; i < n; i++)   // CAMBIO: era i <= n
            if (contents[i] == elt) count++;
        return count;
    }

    //@ requires n <= (Integer.MAX_VALUE - 1) / 2;
    //@ assignable contents, n, contents[*];
    //@ ensures n == \old(n) + 1;
    //@ ensures contents[n - 1] == elt;
    void add(int elt) {
        if (n == contents.length) {
            int[] oldContents = contents;            // CAMBIO: referencia local leída antes del new
            int[] new_contents = new int[2*n + 1];   // CAMBIO: era 2*n (con n == 0 no crecía)
            arraycopy(oldContents, 0, new_contents, 0, n);
            contents = new_contents;
        }
        //@ assert n < contents.length;
        contents[n] = elt;
        n++;
    }

    //@ requires b != null;
    //@ requires (long) n + b.n <= Integer.MAX_VALUE;
    //@ assignable contents, n;
    //@ ensures n == \old(n) + \old(b.n);
    void add(Bag b) {
        int m = b.n;                       // CAMBIO: copia local de b.n
        int[] oldContents = contents;      // CAMBIO: referencias locales leídas antes del new
        int[] bContents = b.contents;      // CAMBIO
        int[] new_contents = new int[n + m];
        arraycopy(oldContents, 0, new_contents, 0, n);
        arraycopy(bContents, 0, new_contents, n, m);   // CAMBIO: era n+1 (dejaba un hueco y se salía del arreglo)
        contents = new_contents;
        n = n + m;   // CAMBIO: línea agregada; antes n nunca se actualizaba
        //@ assert n == contents.length;
    }

    //@ requires a != null;
    //@ requires (long) n + a.length <= Integer.MAX_VALUE;
    //@ assignable contents, n;
    //@ ensures n == \old(n) + a.length;
    void add(int[] a) {
        this.add(new Bag(a));
    }

    //@ requires b != null;
    //@ assignable \nothing;
    //@ ensures n == b.n;
    Bag(Bag b) {
        n = 0;                 // CAMBIO: líneas agregadas; antes contents era null al llamar a add
        contents = new int[0]; // CAMBIO
        this.add(b);
    }

    //@ requires src != null && dest != null;
    //@ requires 0 <= srcOff && 0 <= destOff && 0 <= length;
    //@ requires length <= src.length - srcOff;
    //@ requires length <= dest.length - destOff;
    //@ assignable dest[*];
    private static void arraycopy(int[] src,
                                  int   srcOff,
                                  int[] dest,
                                  int   destOff,
                                  int   length) {
        //@ maintaining 0 <= i && i <= length;
        //@ loop_modifies i, dest[*];
        //@ decreases length - i;
        for (int i = 0; i < length; i++) {
            dest[destOff + i] = src[srcOff + i];
        }
    }

}