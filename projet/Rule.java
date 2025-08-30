package projet;
/**
 * Class representing a rule for borrowing resources in the library.
 * Rules define conditions under which users can borrow resources.
 */
public class Rule {
	private final UserType userType;
    private final ResourceType resourceType;
	private final BookGenre genre;
	private final int borrowDuration;
	private final boolean renewable;
	private final int maxRenewals;
	
	/**
     * Constructor to initialize a Rule using the Builder pattern.
     * 
     * @param builder The builder containing the parameters for the rule.
     */
	public Rule(Builder builder) {
		this.userType=builder.userType;
        this.resourceType = builder.resourceType;
		this.genre=builder.bookGenre;
		this.borrowDuration = builder.borrowDuration;
		this.renewable = builder.renewable;
		this.maxRenewals = builder.maxRenewals;
	}
	// Getters

    /**
     * Gets the user type to which this rule applies.
     * 
     * @return The user type for this rule.
     */
	public UserType getUserType() {
		return userType;
	}
	
	/**
     * Gets the resource type to which this rule applies.
     * 
     * @return The resource type for this rule.
     */
	public ResourceType getResourceType() {
        return resourceType;
    }
	/**
     * Gets the book genre to which this rule applies.
     * 
     * @return The book genre for this rule.
     */
	public BookGenre getBookGenre() {
		return genre;
	}
	/**
     * Gets the duration for which a resource can be borrowed.
     * 
     * @return The borrow duration in days.
     */
	public int getBorrowDuration() {
		return borrowDuration;
	}
	/**
     * Checks if the resource is renewable.
     * 
     * @return True if the resource can be renewed, otherwise false.
     */
	public boolean isRenewable() {
		return renewable;
	}

	/**
     * Gets the maximum number of renewals allowed for the resource.
     * 
     * @return The maximum number of renewals.
     */
	public int getMaxRenewals() {
		return maxRenewals;
	}


	/**
	 * determines if this rule applies to the given user and book
	 * @param user The library user
	 * @param resource The resource being borrowed
	 * @return true if the rule applies, false otherwise
	 */
	
	public boolean appliesTo(LibraryUser user, Resource resource) {
		boolean userMatches= (this.userType==null)|| (user.getUserType()==this.userType);
	    boolean resourceTypeMatches = (this.resourceType == null) || (this.resourceType == resource.getResourceType());
		return userMatches && resourceTypeMatches;

	}
	
	/**
     * Returns a string representation of the rule.
     * 
     * @return A string representation of the rule.
     */
	@Override
	public String toString() {
		return "Rule{"+
				"userType="+ userType+
				", bookGenre="+ genre+
				", borrowDuration=" + borrowDuration+
				", renewable="+ renewable+
				", maxRenewals="+ maxRenewals+
				'}';
	}
	
	/**
     * Checks if this rule is equal to another object.
     * 
     * @param o The object to compare.
     * @return True if the objects are equal, otherwise false.
     */
	@Override
	public boolean equals(Object o) {
		if (this==o) return true;
		if (o==null|| getClass() != o.getClass()) return false;
		
		Rule rule= (Rule) o;
		
		if (borrowDuration != rule.borrowDuration) return false;
		if (renewable!= rule.renewable) return false;
		if (maxRenewals != rule.maxRenewals) return false;
		if (userType != rule.userType) return false;
        if (resourceType != rule.resourceType) return false;
		return genre==rule.genre;
	}
	


	/**
     * Builder class for creating Rule objects.
     */
	public static class Builder {
		private UserType userType=null;
        private ResourceType resourceType = null;
		private BookGenre bookGenre=null;
		private int borrowDuration=3;
		private boolean renewable=false;
		private int maxRenewals=0;
		
		/**
         * Sets the user type for the rule.
         * 
         * @param userType The user type.
         * @return The builder instance.
         */
		public Builder userType(UserType userType) {
			this.userType=userType;
			return this;
		}
		/**
         * Sets the resource type for the rule.
         * 
         * @param resourceType The resource type.
         * @return The builder instance.
         */
		 public Builder resourceType(ResourceType resourceType) {
	            this.resourceType = resourceType;
	            return this;
	        }
		/**
         * Sets the book genre for the rule.
         * 
         * @param bookGenre The book genre.
         * @return The builder instance.
         */
		public Builder bookGenre(BookGenre bookGenre) {
			this.bookGenre=bookGenre;
			return this;
		}
		/**
         * Sets the borrow duration for the rule.
         * 
         * @param borrowDuration The borrow duration in days.
         * @return The builder instance.
         */
		public Builder borrowDuration(int borrowDuration) {
			this.borrowDuration=borrowDuration;
			return this;
		}
		/**
         * Sets whether the resource is renewable.
         * 
         * @param renewable True if the resource can be renewed, otherwise false.
         * @return The builder instance.
         */
		public Builder renewable(boolean renewable) {
			this.renewable=renewable;
			return this;
		} 
		/**
         * Sets the maximum number of renewals allowed.
         * 
         * @param maxRenewals The maximum number of renewals.
         * @return The builder instance.
         */
		public Builder maxRenewals(int maxRenewals) {
			this.maxRenewals=maxRenewals;
			return this;
		}
		/**
         * Builds and returns the Rule object.
         * 
         * @return The created Rule.
         */
		public Rule build() {
			return new Rule(this);
		}
		
		
	}
	

	
	
}
