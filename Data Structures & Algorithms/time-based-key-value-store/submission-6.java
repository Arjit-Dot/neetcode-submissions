class TimeMap {
    Map<String,Map<Integer,String>> store;
    public TimeMap() {
        store=new HashMap<>();
    }
    
    public void set(String key, String value, int timestamp) {
        if(!store.containsKey(key)){
            store.put(key,new LinkedHashMap<>());
        }
        store.get(key).put(timestamp,value);
    }
    
    public String get(String key, int timestamp) {
        if(!store.containsKey(key))return "";
        if(store.get(key).containsKey(timestamp))return store.get(key).get(timestamp);
        else{
            while(timestamp>=0){
                timestamp--;
                if(store.get(key).containsKey(timestamp))return store.get(key).get(timestamp);
            }
        }
        return "";
    }
}
