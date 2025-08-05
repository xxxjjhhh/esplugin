package com.devyummi.plugin.token_filter.chosung;

import org.apache.lucene.analysis.TokenStream;
import org.elasticsearch.common.settings.Settings;
import org.elasticsearch.env.Environment;
import org.elasticsearch.index.IndexSettings;
import org.elasticsearch.index.analysis.AbstractTokenFilterFactory;

public class ChosungTokenFilterFactory extends AbstractTokenFilterFactory {

    public ChosungTokenFilterFactory(IndexSettings indexSettings,
                                     Environment environment,
                                     String name,
                                     Settings settings
    ) {
        super(name, settings);
    }

    @Override
    public TokenStream create(TokenStream tokenStream) {
        return new ChosungTokenFilter(tokenStream);
    }

}
