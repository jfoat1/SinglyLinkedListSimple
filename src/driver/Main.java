package driver;

public class Main {

	public static void main(String[] args) 
	{
		SinglyLinkedList<Integer> list = new SinglyLinkedList<Integer>();
		System.out.println("The Interger List is currently empty.");
		System.out.println("After list.isEmpty():");
		System.out.println(list.isEmpty());
		
		list.append(3);
		list.append(76);
		list.append(42);
		list.append(58);
		System.out.println("After appending 3, 76, 42, and 58: ");
		list.print();
		System.out.println("After prepend(65): ");
		list.prepend(65);
		list.print();
		System.out.println("After insertAfter(42, 27): ");
		list.insertAfter(42, 27);
		list.print();
		System.out.println("After insertBefore(58, 81): ");
		list.insertBefore(58, 81);
		list.print();
		System.out.println("After delete(3): ");
		list.delete(3);
		list.print();
		System.out.println("After remove(): ");
		list.remove(); 
		list.print();
		System.out.println("After sort(): ");
		list.sort(); 
		list.print();
		SinglyLinkedList<Integer> list2 = new SinglyLinkedList<Integer>();
		list2.append(2368);
		list2.append(4);
		list2.append(1004);
		list2.append(675);
		list2.append(675);
		System.out.println("New list: ");
		list2.print();
		System.out.println("After sort(): ");
		list2.sort();
		list2.print(); 
	}

}
