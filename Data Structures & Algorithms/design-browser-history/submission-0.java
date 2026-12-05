class BrowserHistory {

    class Page {
        String url;
        Page next;
        Page prev;
        Page(String url) {
            this.url = url;
        }
    }

    Page head;
    Page browser;
    Page tail;
    public BrowserHistory(String homepage) {
        Page page = new Page(homepage);
        head = page;
        tail = page;
        browser = head;
    }
    
    public void visit(String url) {
        Page page = new Page(url);
        page.prev = browser;
        browser.next = page;
        browser = page;
        tail = browser;
    }
    
    public String back(int steps) {
        while(browser != null && steps > 0) {
            steps--;
            browser = browser.prev;
        }
        if (browser == null) browser = head;
        return browser.url;
    }
    
    public String forward(int steps) {
        while(browser != null && steps > 0) {
            steps--;
            browser = browser.next;
        }
        if (browser == null) browser = tail;
        return browser.url;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */