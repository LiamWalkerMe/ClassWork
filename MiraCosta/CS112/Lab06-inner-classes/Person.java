import java.util.Objects;

public class Person implements Comparable<Person> {
	public class Identity {
		private String pronouns;
		private String background;

		// CONSTRUCTORS //
		public Identity(String pronouns, String background) {
			this.pronouns = pronouns;
			this.background = background;
		}

		public Identity() {
			this.pronouns = DEFAULT_PRONOUNS;
			this.background = DEFAULT_BACKGROUND;
		}

		public String getPronouns() {
			return pronouns;
		}

		public String getBackground() {
			return background;
		}

		// OHTER REQUIRED METHODS //
		@Override
		public String toString() {
			return "My pronouns are: " + pronouns + " and " + background;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj) {
				return true; // Same reference
			}

			if (obj == null || getClass() != obj.getClass()) {
				return false; // Type check
			}

			Identity identity = (Identity) obj;
			return Objects.equals(pronouns, identity.pronouns) &&
					Objects.equals(background, identity.background);
		}

	}

	// CONSTANT VARIABLES
	public static final String DEFAULT_NAME = "Jamie Doe";
	public static final String DEFAULT_PRONOUNS = "Unknown";
	public static final String DEFAULT_BACKGROUND = "Unknown";
	public static final int DEFAULT_PRIVILEGE = 100;

	// INSTANCE VARIABLES
	private String name;
	private Identity identity;
	private int privilege;

	// CONSTRUCTORS
	public Person(String name, String pronouns, String background, int privilege) {
		this.setAll(name, pronouns, background, privilege);
	}

	public Person() {
		this(DEFAULT_NAME, DEFAULT_PRONOUNS, DEFAULT_BACKGROUND, DEFAULT_PRIVILEGE);

	}

	public Person(Person original) {
		if (original == null) {
			throw new IllegalArgumentException("Cannot copy null obect in Person copy constructor");
		} else {
			this.setAll(original.name, original.identity.getPronouns(), original.identity.getBackground(),
					original.privilege);
		}
	}

	// MUTATORS/SETTERS
	public void setName(String name) {
		this.name = name;
	}

	public void setIdentity(String pronouns, String background) {
		this.identity = new Identity(pronouns, background);
	}

	public void setPrivilege(int privilege) {
		this.privilege = privilege;
	}

	public void setAll(String name, String pronouns, String background, int privilege) {
		this.setPrivilege(privilege);
		this.setName(name);
		this.setIdentity(pronouns, background);
	}

	// ACCESSORS / GETTERS
	public String getName() {
		return this.name;
	}

	public Identity getIdentity() {
		return this.identity;
	}

	public int getPrivilege() {
		return this.privilege;
	}

	// OTHER REQUIRED METHODS
	@Override
	public String toString() {
		return "My name is " + this.name + " and " + this.identity + "\n"
				+ "According to this calculator I ended up with " + this.privilege + " estimated privilege points";
	}

	@Override
	public boolean equals(Object other) {
		if (other == null || (!(other instanceof Person))) {
			return false;
		}

		Person otherPerson = (Person) other;
		return this.name.equals(otherPerson.name) && this.identity.equals(otherPerson.identity) &&
				this.privilege == otherPerson.privilege;
	}

	// INTERFACE METHODS
	@Override
	public int compareTo(Person other) {
		return Integer.compare(this.privilege, other.getPrivilege());
	}
}