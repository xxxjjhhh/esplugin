package com.devyummi.plugin;

import com.devyummi.plugin.token_filter.chosung.ChosungTokenFilterFactory;
import org.elasticsearch.index.analysis.CharFilterFactory;
import org.elasticsearch.index.analysis.TokenFilterFactory;
import org.elasticsearch.index.analysis.TokenizerFactory;
import org.elasticsearch.indices.analysis.AnalysisModule;
import org.elasticsearch.plugins.AnalysisPlugin;
import org.elasticsearch.plugins.Plugin;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DevyummiAnalyzerPlugin extends Plugin implements AnalysisPlugin {


    // char_filter
    @Override
    public Map<String, AnalysisModule.AnalysisProvider<CharFilterFactory>> getCharFilters() {

        return Collections.emptyMap();
    }

    // tokenizer
    @Override
    public Map<String, AnalysisModule.AnalysisProvider<TokenizerFactory>> getTokenizers() {

        return Collections.emptyMap();
    }

    // token_filter
    @Override
    public Map<String, AnalysisModule.AnalysisProvider<TokenFilterFactory>> getTokenFilters() {

        Map<String, AnalysisModule.AnalysisProvider<TokenFilterFactory>> list = new HashMap<>();
        list.put("chosung_token_filter", ChosungTokenFilterFactory::new);

        return list;
    }

}
