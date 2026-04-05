package org.example;

import org.example.adapter.AdapterDemo;
import org.example.builder.BuilderDemo;
import org.example.chain.ChainDemo;
import org.example.decorator.DecoratorDemo;
import org.example.proxy.ProxyDemo;
import org.example.strategy.StrategyDemo;

public final class PatternDemoRunner {
    private PatternDemoRunner(){}
    public static void runAll(){
        StrategyDemo.run();
        ChainDemo.run();
        BuilderDemo.run();
        ProxyDemo.run();
        DecoratorDemo.run();
        AdapterDemo.run();
    }
}