///////////////////////////////////////////////////////////////////////////////////////////////////
//
//      Class Name      :   node
//      Description     :   Represents a single node of a Singly Linear Linked List containing
//                          generic data and a reference to the next node.
//      Date            :   19/12/2026
//      Author          :   Kalpesh Balappa Bondre
//
///////////////////////////////////////////////////////////////////////////////////////////////////

class node<T>
{
    public T data;
    public node<T> next;

    public node(T iNo)
    {
        data = iNo;
        next = null;
    }
}

///////////////////////////////////////////////////////////////////////////////////////////////////
//
//      Class Name      :   SinglyLL
//      Description     :   Generic implementation of a Singly Linear Linked List supporting
//                          insertion, deletion, traversal, and node counting operations.
//      Date            :   19/12/2026
//      Author          :   Kalpesh Balappa Bondre
//
///////////////////////////////////////////////////////////////////////////////////////////////////

class SinglyLL<T>
{
    public node<T> first;
    public int iCount;

    ///////////////////////////////////////////////////////////////////////////////////////////////
    //
    //      Function Name   :   SinglyLL
    //      Input           :   None
    //      Output          :   None
    //      Description     :   Constructor that initializes first to null and iCount to 0.
    //      Date            :   19/12/2026
    //      Author          :   Kalpesh Balappa Bondre
    //
    ///////////////////////////////////////////////////////////////////////////////////////////////

    public SinglyLL()
    {
        System.out.println("Linked List Object created ");
        first = null;
        iCount = 0;
    }

    ///////////////////////////////////////////////////////////////////////////////////////////////
    //
    //      Function Name   :   InsertFirst
    //      Input           :   T (Data)
    //      Output          :   void
    //      Description     :   Inserts a new node at the beginning of the singly linear linked list.
    //      Date            :   19/12/2026
    //      Author          :   Kalpesh Balappa Bondre
    //
    ///////////////////////////////////////////////////////////////////////////////////////////////

    public void InsertFirst(T iNo)
    {
        node<T> newn = null;

        newn = new node<T>(iNo);

        if(first == null)
        {
            first = newn;
        }
        else
        {
            newn.next = first;
            first = newn;
        }

        iCount++;
    }

    ///////////////////////////////////////////////////////////////////////////////////////////////
    //
    //      Function Name   :   InsertLast
    //      Input           :   T (Data)
    //      Output          :   void
    //      Description     :   Inserts a new node at the end of the singly linear linked list.
    //      Date            :   19/12/2026
    //      Author          :   Kalpesh Balappa Bondre
    //
    ///////////////////////////////////////////////////////////////////////////////////////////////

    public void InsertLast(T iNo)
    {
        node<T> newn = null;
        node<T> temp = null;

        newn = new node<T>(iNo);

        if(first == null)
        {
            first = newn;
        }
        else
        {
            temp = first;

            while(temp.next != null)
            {
                temp = temp.next;
            }

            temp.next = newn;
        }

        iCount++;
    }

    ///////////////////////////////////////////////////////////////////////////////////////////////
    //
    //      Function Name   :   InsertAtPos
    //      Input           :   T (Data), int (Position)
    //      Output          :   void
    //      Description     :   Inserts a new node at the specified position.
    //      Date            :   19/12/2026
    //      Author          :   Kalpesh Balappa Bondre
    //
    ///////////////////////////////////////////////////////////////////////////////////////////////

    public void InsertAtPos(T iNo, int iPos)
    {
        int i = 0;
        node<T> newn = null;
        node<T> temp = null;

        if((iPos < 1) || (iPos > iCount + 1))
        {
            System.out.println("Invalid Position");
            return;
        }
        if(iPos == 1)
        {
            InsertFirst(iNo);
        }
        else if(iPos == iCount + 1)
        {
            InsertLast(iNo);
        }
        else
        {
            newn = new node<T>(iNo);

            temp = first;

            for(i = 1; i < iPos - 1; i++)
            {
                temp = temp.next;
            }

            newn.next = temp.next;
            temp.next = newn;

            iCount++;
        }
    }

    ///////////////////////////////////////////////////////////////////////////////////////////////
    //
    //      Function Name   :   DeleteFirst
    //      Input           :   None
    //      Output          :   void
    //      Description     :   Deletes the first node of the singly linear linked list.
    //      Date            :   19/12/2026
    //      Author          :   Kalpesh Balappa Bondre
    //
    ///////////////////////////////////////////////////////////////////////////////////////////////

    public void DeleteFirst()
    {
        if(first == null)
        {
            return;
        }
        else if(first.next == null)
        {
            first = null;

            System.gc();
        }
        else
        {
            first = first.next;

            System.gc();
        }
        iCount--;
    }

    ///////////////////////////////////////////////////////////////////////////////////////////////
    //
    //      Function Name   :   DeleteLast
    //      Input           :   None
    //      Output          :   void
    //      Description     :   Deletes the last node of the singly linear linked list.
    //      Date            :   19/12/2026
    //      Author          :   Kalpesh Balappa Bondre
    //
    ///////////////////////////////////////////////////////////////////////////////////////////////

    public void DeleteLast()
    {
        node<T> temp = null;

        if(first == null)
        {
            return;
        }
        else if(first.next == null)
        {
            first = null;

            System.gc();
        }
        else
        {
            temp = first;

            while(temp.next.next != null)
            {
                temp = temp.next;
            }

            temp.next = null;

            System.gc();
        }
        iCount--;
    }

    ///////////////////////////////////////////////////////////////////////////////////////////////
    //
    //      Function Name   :   DeleteAtPos
    //      Input           :   int (Position)
    //      Output          :   void
    //      Description     :   Deletes a node from the specified position.
    //      Date            :   19/12/2026
    //      Author          :   Kalpesh Balappa Bondre
    //
    ///////////////////////////////////////////////////////////////////////////////////////////////

    public void DeleteAtPos(int iPos)
    {
        int i = 0;
        node<T> temp = null;

        if((iPos < 1) || (iPos > iCount))
        {
            System.out.println("Invalid Position");
            return;
        }
        if(iPos == 1)
        {
            DeleteFirst();
        }
        else if(iPos == iCount)
        {
            DeleteLast();
        }
        else
        {
            temp = first;

            for(i = 1; i < iPos - 1; i++)
            {
                temp = temp.next;
            }

            temp.next = temp.next.next;

            System.gc();

            iCount--;
        }
    }

    ///////////////////////////////////////////////////////////////////////////////////////////////
    //
    //      Function Name   :   Display
    //      Input           :   None
    //      Output          :   void
    //      Description     :   Displays all elements in the singly linear linked list.
    //      Date            :   19/12/2026
    //      Author          :   Kalpesh Balappa Bondre
    //
    ///////////////////////////////////////////////////////////////////////////////////////////////

    public void Display()
    {
        node<T> temp = null;

        temp = first;

        if(first == null)
        {
            System.out.println("Linked List is Empty");
            return;
        }
        while(temp != null)
        {
            System.out.print("|" + temp.data + "|->");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    ///////////////////////////////////////////////////////////////////////////////////////////////
    //
    //      Function Name   :   Count
    //      Input           :   None
    //      Output          :   int
    //      Description     :   Counts the total number of nodes in the singly linear linked list.
    //      Date            :   19/12/2026
    //      Author          :   Kalpesh Balappa Bondre
    //
    ///////////////////////////////////////////////////////////////////////////////////////////////

    public int Count()
    {
        return iCount;
    }
}

///////////////////////////////////////////////////////////////////////////////////////////////////
//
//      Main Entry Point Class
//
///////////////////////////////////////////////////////////////////////////////////////////////////

class SinglyLinearLinkedList
{
    public static void main(String A[])
    {
        SinglyLL<Integer> obj = new SinglyLL<Integer>();
        int iRet = 0;

        obj.InsertFirst(51);
        obj.InsertFirst(21);
        obj.InsertFirst(11);

        obj.InsertLast(101);
        obj.InsertLast(111);
        obj.InsertLast(121);

        obj.Display();

        iRet = obj.Count();
        System.out.println("Number of Elements are : " + iRet);

        obj.InsertAtPos(105, 5);

        obj.Display();

        iRet = obj.Count();
        System.out.println("Number of Elements are : " + iRet);

        obj.DeleteAtPos(5);

        obj.Display();

        iRet = obj.Count();
        System.out.println("Number of Elements are : " + iRet);
    }
}
