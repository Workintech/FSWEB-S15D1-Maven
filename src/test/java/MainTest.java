import org.example.mobile.Contact;
import org.example.mobile.MobilePhone;
import org.example.models.Grocery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(ResultAnalyzer.class)
public class MainTest {

    MobilePhone mobilePhone;

    @BeforeEach
    void setUp() {
        Grocery.groceryList.clear();
        List<Contact> contacts = new ArrayList<>();
        contacts.add(new Contact("John Doe", "123123123"));
        contacts.add(new Contact("Jane Doe", "124124124"));
        contacts.add(new Contact("Baby Doe", "125125125"));
        mobilePhone = new MobilePhone("11111111", contacts);
    }

    @DisplayName("addItems methodu doğru çalışıyor mu mu?")
    @Test
    public void testAddItemsMethod() throws NoSuchFieldException {
        Grocery.groceryList.add("tomato");
        Grocery.addItems("lemon");
        Grocery.addItems("cherry,artichoke");

        assertEquals(4, Grocery.groceryList.size());
        assertEquals(true, Grocery.groceryList.contains("lemon"));
        assertEquals(true, Grocery.groceryList.contains("cherry"));
        assertEquals(true, Grocery.groceryList.contains("artichoke"));
    }

    @DisplayName("addItems methodu aynı elemanları eklemiyor mu?")
    @Test
    public void testAddItemsWithSameValues() throws NoSuchFieldException {
        Grocery.groceryList.add("tomato");
        Grocery.addItems("tomato");
        Grocery.addItems("cherry,artichoke");
        Grocery.addItems("cherry,potato");

        assertEquals(4, Grocery.groceryList.size());
    }

    @DisplayName("addItems methodu sonrasında liste sort ediliyor mu?")
    @Test
    public void testAddItemsSorted()  {
        Grocery.groceryList.add("tomato");
        Grocery.addItems("tomato");
        Grocery.addItems("cherry,artichoke");
        Grocery.addItems("cherry,potato");

        assertEquals("artichoke", Grocery.groceryList.get(0));
    }

    @DisplayName("removeItems methodu doğru çalışıyor mu mu?")
    @Test
    public void testRemoveItemsMethod() throws NoSuchFieldException {
        Grocery.groceryList.add("tomato");
        Grocery.groceryList.add("lemon");
        Grocery.groceryList.add("cherry");
        Grocery.groceryList.add("banana");

        Grocery.removeItems("cherry");
        assertEquals(3, Grocery.groceryList.size());
        assertEquals(false, Grocery.groceryList.contains("cherry"));

        Grocery.removeItems("lemon,banana");
        assertEquals(1, Grocery.groceryList.size());
        assertEquals(false, Grocery.groceryList.contains("lemon"));
        assertEquals(false, Grocery.groceryList.contains("banana"));
    }


    @DisplayName("removeItems methodu sonrasında liste sort ediliyor mu?")
    @Test
    public void testRemoveItemsSorted()  {
        Grocery.groceryList.add("tomato");
        Grocery.addItems("tomato");
        Grocery.addItems("cherry,artichoke");
        Grocery.addItems("cherry,potato");

        assertEquals("artichoke", Grocery.groceryList.get(0));
    }

    @DisplayName("checkItemsInList methodu doğru çalışıyor mu?")
    @Test
    public void testCheckItemsInListSorted()  {
        Grocery.groceryList.add("tomato");
        Grocery.groceryList.add("potato");

        assertEquals(true, Grocery.groceryList.contains("potato"));
        assertEquals(false, Grocery.groceryList.contains("onion"));
    }

    @DisplayName("printSorted methodu doğru çalışıyor mu?")
    @Test
    public void testPrintSortedInListSorted()  {
        Grocery.groceryList.add("tomato");
        Grocery.groceryList.add("potato");
        Grocery.printSorted();
        assertEquals("potato", Grocery.groceryList.get(0));
    }

    @DisplayName("createNewContact methodu doğru çalışıyor mu?")
    @Test
    public void testCreateNewContact()  {
        mobilePhone.addNewContact(new Contact("Test", "12345678"));
        assertEquals(4, mobilePhone.getMyContacts().size());
        assertEquals("Test", mobilePhone.getMyContacts().get(3).getName());
    }

    @DisplayName("updateNewContact methodu doğru çalışıyor mu?")
    @Test
    public void testUpdateContact()  {
        Contact contact = new Contact("Test", "12345678");
        mobilePhone.addNewContact(contact);
        Contact updatedContact = new Contact("Test", "12345679");

        assertEquals(true, mobilePhone.updateContact(contact, updatedContact));
        assertEquals(4, mobilePhone.getMyContacts().size());
    }

    @DisplayName("removeNewContact methodu doğru çalışıyor mu?")
    @Test
    public void testRemoveContact()  {
        Contact contact = new Contact("Test", "12345678");
        mobilePhone.addNewContact(new Contact("Test", "12345678"));

        assertEquals(true, mobilePhone.removeContact(contact));
        assertEquals(3, mobilePhone.getMyContacts().size());
    }

    @DisplayName("findContact(Contact) methodu doğru çalışıyor mu?")
    @Test
    public void testFindContact()  {
        Contact contact = new Contact("Test", "12345678");
        mobilePhone.addNewContact(new Contact("Test", "12345678"));

        assertEquals(3, mobilePhone.findContact(contact));
    }

    @DisplayName("findContact(String) methodu doğru çalışıyor mu?")
    @Test
    public void testFindContactString()  {
        Contact contact = new Contact("Test", "12345678");
        mobilePhone.addNewContact(new Contact("Test", "12345678"));

        assertEquals(3, mobilePhone.findContact(contact.getName()));
    }

    @DisplayName("queryContact(String) methodu doğru çalışıyor mu?")
    @Test
    public void testQueryContactString()  {
        Contact contact = new Contact("Test", "12345678");
        mobilePhone.addNewContact(new Contact("Test", "12345678"));

        assertEquals(contact, mobilePhone.queryContact(contact.getName()));
    }
}
