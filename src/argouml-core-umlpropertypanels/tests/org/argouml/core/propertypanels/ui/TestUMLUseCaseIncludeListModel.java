package org.argouml.core.propertypanels.ui;

import junit.framework.TestCase;

import org.argouml.core.propertypanels.ModelTestSupport;
import org.argouml.model.Model;
import org.argouml.model.UseCasesFacade;
import org.argouml.model.UseCasesFactory;

/**
 * Checks include queries through the narrow facade and its list consumer.
 */
public class TestUMLUseCaseIncludeListModel extends TestCase {

    @Override
    protected void setUp() throws Exception {
        super.setUp();
        ModelTestSupport.initializeModel();
    }

    /**
     * An include remains visible through both facades and the list model.
     */
    public void testIncludesThroughUseCasesFacade() {
        UseCasesFacade facade = Model.getFacade();
        UseCasesFactory factory = Model.getUseCasesFactory();
        Object base = factory.createUseCase();
        Object addition = factory.createUseCase();
        assertTrue(facade.isAUseCase(base));
        assertTrue(facade.getIncludes(base).isEmpty());

        Object include = factory.buildInclude(base, addition);
        Object unrelatedInclude = factory.createInclude();
        UMLUseCaseIncludeListModel listModel =
            new UMLUseCaseIncludeListModel(base);

        assertTrue(facade.isAInclude(include));
        assertSame(addition, facade.getAddition(include));
        assertTrue(facade.getIncludes(base).contains(include));
        assertTrue(Model.getFacade().getIncludes(base).contains(include));
        assertEquals(1, listModel.getSize());
        assertSame(include, listModel.getElementAt(0));
        assertTrue(listModel.isValidElement(include));
        assertFalse(listModel.isValidElement(unrelatedInclude));
    }
}
