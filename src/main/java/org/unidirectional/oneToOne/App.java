package org.unidirectional.oneToOne;

import org.unidirectional.oneToOne.Utility.HibernateUtility;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        HibernateUtility.getsessionFactory();
    }
}
