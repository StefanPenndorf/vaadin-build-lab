package com.example.vaadin.views.helloworld;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.Tag;
import com.vaadin.flow.component.dependency.JsModule;
import com.vaadin.flow.component.dependency.NpmPackage;

@NpmPackage(value = "@material/mwc-slider", version = "0.27.0")
@JsModule("@material/mwc-slider/slider.js")
@Tag( "mwc-slider")
public class MyComponent extends Component {

     MyComponent() {
        super();
    }
}
