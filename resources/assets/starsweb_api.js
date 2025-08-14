window.close = function() {
    if (window.starsweb.app.close != null) {
        window.starsweb.app.close();
        return
    }
    window.starsweb.app.execute('close');
};

window.starsExecute = function() {
    window.starsweb.app.execute(arguments[0]);
};

window.starsweb = {
    
    auth : {},
   
    $client : {
        sendMsgToClient : function () {
            if (arguments.length > 0) {
                for (var i = 0; i < arguments.length; i++) {
                    if (arguments[i]) {
                        if (typeof arguments[i] === 'object') {
                            arguments[i] = JSON.stringify(arguments[i]);
                        }
                        arguments[i] = encodeURIComponent(arguments[i]);
                    }
                }
                var msg = Array.prototype.slice.call(arguments, 0).join("/");
                window.starsweb.$client.log("sendMsgToClient: ".concat(msg));
                if (window.$encodedStars && window.$encodedStars.postMessage) {
                    window.$encodedStars.postMessage(msg);
                } else if (window.webkit && window.webkit.messageHandlers && window.webkit.messageHandlers.$encodedStars && window.webkit.messageHandlers.$encodedStars.postMessage) {
                    window.webkit.messageHandlers.$encodedStars.postMessage(msg);
                }
            }
        },

        dispatchEventToStarsWithJson : function(name, payload) {
             window.starsweb.$client.log("dispatchEventToStarsWithJson: " + name + " payload " + JSON.stringify(payload));
             var detail = {};
             detail.payload = payload;

             return window.document.dispatchEvent(new CustomEvent(name,
                 {
                     'bubbles': true,
                     'cancelable': true,
                     'detail': detail
                 }));
        },

        forceCloseData : {
            enabled : false,
            forceTimeDiff : 3000,
            clicksUntilActive : 4,
            timestamps : []
        },

        forceClose : function () {
            if (window.starsweb.$client.forceCloseData.enabled) {
                window.starsweb.$client.forceCloseData.timestamps.push(Date.now());
                let len = window.starsweb.$client.forceCloseData.timestamps.length;
                if (len > window.starsweb.$client.forceCloseData.clicksUntilActive) {
                    let diff = window.starsweb.$client.forceCloseData.timestamps[len - 1] - window.starsweb.$client.forceCloseData.timestamps[len - window.starsweb.$client.forceCloseData.clicksUntilActive - 1];
                    if (diff < window.starsweb.$client.forceCloseData.forceTimeDiff) {
                        window.starsweb.$client.log("forceClose() return true");
                        return true;
                    }
                }
            }
            return false
        },

        enableForceClose : function(value) {
            window.starsweb.$client.forceCloseData.enabled = value;
        },

        beforeClose : function() {
            if (window.starsweb.$client.dispatchEventToStarsWithJson("starsbeforeclose", null)) {
                window.close();
            }
			else if(window.starsweb.$client.forceClose()) {
				window.starsweb.app.forceClose();
			}
        },

        updateAuth : function (token, signature, webId) {
            var authObj = window.starsweb.auth;
            var isLogin = token.length > 0;
            authObj.token = token;
            authObj.signature = signature;
            authObj.webId = webId;

            window.starsweb.$client.dispatchEventToStarsWithJson(isLogin ? "starslogin" : "starslogout", null);
        },

        notifyStarsReady : function() {
            window.starsweb.app.ready = true;
            window.starsweb.$client.dispatchEventToStarsWithJson("starsready", null)
        },

        log : function(msg) {
            if (window.starsweb.$client.debugMode) {
                console.log(msg);
            }
        },

        initSendMsgToClientSingleFunction : function (obj, item, itemArray, position) {
            var currentItemName = itemArray[position];
            if (itemArray.length == position + 1) {
                obj[currentItemName] = function() { window.starsweb.$client.sendMsgToClient.apply(window, [item].concat(Array.prototype.slice.call(arguments)));};
            } else {
                var nextObj = obj[itemArray[position]];
                if (nextObj == null) {
                    nextObj = obj[itemArray[position]] = {};
                }
                starsweb.$client.initSendMsgToClientSingleFunction(nextObj, item, itemArray, position + 1);
            }
        },

        initSendMsgToClientFunctions : function () {
            for (var i = 0; i < arguments.length; i++) {
                starsweb.$client.initSendMsgToClientSingleFunction(window.starsweb, arguments[i], arguments[i].split('.'), 0);
            }
        },

        initClientFunction : function () {
            starsweb.$client.initSendMsgToClientSingleFunction(window, arguments[0], arguments[0].split('.'), 0);
        },

        stringToJson : function (str) {
            if (str != null) {
                try {
                    var json = JSON.parse(str);
                    if (typeof json === 'object') {
                        return json;
                    }

                } catch (e) {
                    console.log("stringToJson" +  str + " is not a json " + e);
                }
            }
            return null;
        },

        createObjIfNull : function (objPath) {
            var obj = window;
            var itemArray = objPath.split('.');
            for (var i = 0; i < itemArray.length; i++) {
                if (obj[itemArray[i]] == null) {
                    obj[itemArray[i]] = {};
                }
                obj = obj[itemArray[i]];
            }
        }
    }

};

window.starsweb.$client.sendMsgToClient("initStarsWeb");
