package projet;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/**
 * Class for managing rules that determine borrowing conditions in the library.
 */
public class Rules {

	
	private final Map<ResourceType, Map<UserType, Rule>> rulesMap; 
	/**
     * Constructor to initialize the Rules manager.
     */
	public Rules() {
		this.rulesMap= new HashMap<>();
	}
	/**
     * Adds or updates a rule.
     * 
     * @param rule The rule to add or update.
     */
	public void addOrUpdateRule(Rule rule) {
		ResourceType resourceType= rule.getResourceType();
		UserType userType= rule.getUserType();
		rulesMap.computeIfAbsent(resourceType, k-> new HashMap<>()).put(userType, rule);
	}
	/**
     * Removes a rule.
     *
     * @param resourceType The resource type.
     * @param userType     The user type.
     * @return True if the rule was removed, false otherwise.
     */
    public boolean removeRule(ResourceType resourceType, UserType userType) {
    	Map<UserType, Rule> userRules = rulesMap.get(resourceType);
    	if (userRules != null) {
            return userRules.remove(userType) != null;
        }
        return false;
    }
    
    /**
     * Gets a rule for the given resource type and user type.
     *
     * @param resourceType The resource type.
     * @param userType     The user type.
     * @return The rule if found, otherwise null.
     */
    public Rule getRule(ResourceType resourceType, UserType userType) {
        Map<UserType, Rule> userRules = rulesMap.get(resourceType);
        if (userRules != null) {
            return userRules.get(userType);
        }
        return null;
    }
    
    /**
     * Gets all rules for a specific resource type. 
     * @param resourceType The resource type
     * @return An unmodifiable map of user types to rules for the given resource type
     */
    public Map<UserType, Rule> getRulesByResourceType(ResourceType resourceType){
    	Map<UserType, Rule> userRules= rulesMap.get(resourceType);
    	if (userRules!=null) {
    		return Collections.unmodifiableMap(userRules);
    	}
    	else {
    		return Collections.emptyMap();
    	}
    }
    
    
 
	/**
     * Finds the applicable rule for a given user and resource.
     * 
     * @param user The libraryUser. 
     * @param resource The resource being borrowed. 
     * @return The applicable rule if found, otherwise null.
     */
	public Rule findApplicableRule(LibraryUser user, Resource resource) {
		ResourceType resourceType= resource.getResourceType();
		UserType userType= user.getUserType();
		return getRule(resourceType, userType);
	}
	/**
	 * Checks if rules map contains a rule for the given resource type.
	 * @param resourceType
	 * @return True if there are rules for the resourceType, false otherwise. 
	 */
	public boolean containsResourceType(ResourceType resourceType) {
		return rulesMap.containsKey(resourceType);
	}
	
	
	/**
	 * Returns an unmodifiable view of the entire rulesMap (to prevent external modifications )
	 * <p> Cette method returns a nested map that maps each ResourceType to
	 * another map that maps UserType to Rule
	 * @return an unmodifiable map of resource types to maps of user types to rules. 
	 */
	
	public Map<ResourceType, Map<UserType,Rule>> getRulesMap(){
        Map<ResourceType, Map<UserType, Rule>> getMap = new HashMap<>();
        for (Map.Entry<ResourceType, Map<UserType,Rule>> entry: rulesMap.entrySet()) {
        	getMap.put(entry.getKey(), Collections.unmodifiableMap(entry.getValue()));
        }
        return Collections.unmodifiableMap(getMap);
	}

}
