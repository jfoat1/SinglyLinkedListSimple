package driver;

public class SinglyLinkedList<T extends Comparable<T>> {
	
	private Node<T> header; 

	public SinglyLinkedList()
	{
		this.header = null; 
	}
	
	public Node<T> getHeader()
	{
		return this.header;
	}
	
	//Returns if the list is empty or not
	public boolean isEmpty()
	{
		if(this.header == null)
		{
			return true; 
		}
		else
		{
			return false; 
		}
	}
	
	//Returns the total number of nodes in the list
	public int length()
	{
		if(this.isEmpty())
		{
			return 0; 
		}
		else 
		{
			int counter = 1; 
			Node<T> currNode = header; 
			while(currNode.getNextNode() != null)
			{
				currNode = currNode.getNextNode();
				counter++; 
			}
			return counter; 
		}
	}
	
	//Prints out the values within the list
	public void print()
	{
		if(this.isEmpty())
		{
			System.out.println("This list is empty!");
			return; 
		}
		Node<T> currNode = this.header; 
		for(int i = 0; i < this.length(); i++)
		{
			System.out.print(currNode.getValue() + " ");
			currNode = currNode.getNextNode();
		}
		System.out.println();
	}
	
	//Searches for a value, returning a boolean for whether it exists or not
	public boolean search(T value)
	{
		Node<T> currNode = this.header; 
		for(int i = 0; i < this.length(); i++)
		{
			if(currNode.getValue() == value)
			{
				return true;
			}
			currNode = currNode.getNextNode();
		}
		return false; 
	}
	
	//Searches for and returns a specific Node 
	public Node<T> searchNode(T value)
	{
		Node<T> currNode = this.header; 
		for(int i = 0; i < this.length(); i++)
		{
			if(currNode.getValue() == value)
			{
				return currNode;
			}
			currNode = currNode.getNextNode();
		}
		return null; 
	}
	
	//Searches for and returns the Node before a value
	//Primarily useful for insert functions
	public Node<T> searchNodeBefore(T value)
	{
		Node<T> currNode = this.header; 
		Node<T> prevNode = null; 
		for(int i = 0; i < this.length(); i++)
		{
			if(currNode.getValue() == value)
			{
				return prevNode;
			}
			prevNode = currNode; 
			currNode = currNode.getNextNode();
		}
		return null; 
	}
	
	//Sorts the list in ascending order using selection sort
	//The sorting algorithm loops through the entire list and finds the smallest
	//value. This smallest value is then switched with the value in the Node 
	//foremost node. This process continues until the list sorts the smallest values
	//to the front and the largest to the end. 
	public void sort()
	{
		Node<T> currNode = this.header; 
		for(int i = 0; i < this.length(); i++)
		{
			Node<T> lowNode = null; 
			Node<T> innerCurrNode = currNode; 
			for(int j = 0; j < this.length() - 1; j++)
			{
				if(innerCurrNode == null)
				{
					break; 
				}
				if(lowNode == null || innerCurrNode.getValue().compareTo(lowNode.getValue()) < 0)
				{					
					lowNode = innerCurrNode; 
				}
				if(innerCurrNode != null) 
				{
					innerCurrNode = innerCurrNode.getNextNode(); 
				}
			}
			T temp = currNode.getValue();
			currNode.setValue(lowNode.getValue());
			lowNode.setValue(temp);
			currNode = currNode.getNextNode();
		}
	}
	
	//Append a node with value to the end of the list
	public void append(T value)
	{
		Node<T> n = new Node<T>(value);
		if(this.isEmpty())
		{
			this.header = n;
		}
		else
		{
			Node<T> tail = this.header; 
			while(tail.getNextNode() != null)
			{
				tail = tail.getNextNode();
			}
			tail.setNextNode(n);
		}
	}
	
	//Prepend a node with value to the beginning of the list
	public void prepend(T value)
	{
		Node<T> n = new Node<T>(value);
		if(this.isEmpty())
		{
			this.header = n;
		}
		else
		{
			n.setNextNode(this.header);
			this.header = n;
		}
	}
	
	//Insert a node with value after the first node with target
	public void insertAfter(T target, T value)
	{
		Node<T> n = new Node<T>(value);
		if(this.isEmpty() || this.search(target) == false)
		{
			System.out.println("Target not found. No action proceeded.");
			return;
		}
		else
		{
			Node<T> beforeNode = this.searchNode(target);
			if(beforeNode.getNextNode() == null)
			{
				beforeNode.setNextNode(n);
			}
			else
			{
				n.setNextNode(beforeNode.getNextNode());
				beforeNode.setNextNode(n);
			}
		}
	}
	
	//Insert a node with value before the first node with target
	public void insertBefore(T target, T value)
	{
		Node<T> n = new Node<T>(value);
		if(this.isEmpty() || this.search(target) == false)
		{
			System.out.println("Target not found. No action proceeded.");
			return;
		}
		else
		{
			Node<T> afterNode = this.searchNode(target);
			if(this.header == afterNode)
			{
				n.setNextNode(afterNode);
				this.header = n; 
			}
			else
			{
				Node<T> prevNode = this.searchNodeBefore(target);
				n.setNextNode(afterNode);
				prevNode.setNextNode(n);
			}
		}
	}

	//Delete the first node containing value
	public void delete(T value)
	{
		if(this.isEmpty())
		{
			System.out.println("This list is empty. No action proceeded.");
			return;
		}
		Node<T> deleteNode = this.searchNode(value);
		if(this.header == deleteNode)
		{
			this.header = deleteNode.getNextNode();
			deleteNode.setNextNode(null); 
		}
		else if(deleteNode.getNextNode() == null)
		{
			Node<T> beforeNode = this.searchNodeBefore(value);
			beforeNode.setNextNode(null);
		}
		else
		{
			Node<T> beforeNode = this.searchNodeBefore(value);
			beforeNode.setNextNode(deleteNode.getNextNode());
			deleteNode.setNextNode(null);
		}
	}
	
	//Removes the last node of the list
	public void remove()
	{
		if(this.isEmpty())
		{
			System.out.println("This list is empty. No action proceeded.");
			return; 
		}
		if(this.header.getNextNode() == null)
		{
			this.header = null;
		}
		else
		{
			Node<T> currNode = this.header;
			Node<T> beforeNode = null; 
			for(int i = 0; i < this.length(); i++)
			{
				if(currNode.getNextNode() == null)
				{
					break; 
				}
				beforeNode = currNode; 
				currNode = currNode.getNextNode();
			}
			beforeNode.setNextNode(null);
		}
	}
	
}
