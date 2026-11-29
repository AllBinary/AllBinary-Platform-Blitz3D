; jpackage org.allbinary.input.automation.module
; jclass AbstractInputAutomationFactory extends InputAutomationModuleFactoryInterface
; jfield AbstractInputAutomationFactory name jPanel helpSet
Global AbstractInputAutomationFactory__sinit% = 0
Function AbstractInputAutomationFactory__clinit%()
    If (AbstractInputAutomationFactory__sinit <> 0) Then
        Return 0
    EndIf
    AbstractInputAutomationFactory__sinit = 1
    InputAutomationModuleFactoryInterface__clinit()
    Return 0
    Return 0
End Function
Function AbstractInputAutomationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationFactory__init_3%(this%, p_name%, p_jPanel%, p_helpSet%)
    Local l_name%, l_jPanel%, l_helpSet%
    l_name = p_name
    l_jPanel = p_jPanel
    l_helpSet = p_helpSet
    InputAutomationModuleFactoryInterface__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbstractInputAutomationFactory__initFields(this)
    AbstractInputAutomationFactory__uset_name(this, l_name)
    AbstractInputAutomationFactory__uset_jPanel(this, l_jPanel)
    AbstractInputAutomationFactory__uset_helpSet(this, l_helpSet)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationFactory__new_3%(p_name%, p_jPanel%, p_helpSet%)
    Local this%
    AbstractInputAutomationFactory__clinit()
    this = jnew(jcid_AbstractInputAutomationFactory, jsize_AbstractInputAutomationFactory)
    AbstractInputAutomationFactory__init_3(this, p_name, p_jPanel, p_helpSet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbstractInputAutomationFactory__init_2%(this%, p_name%, p_jPanel%)
    Local l_name%, l_jPanel%, l_url%
    l_name = p_name
    l_jPanel = p_jPanel
    InputAutomationModuleFactoryInterface__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbstractInputAutomationFactory__initFields(this)
    AbstractInputAutomationFactory__uset_name(this, l_name)
    AbstractInputAutomationFactory__uset_jPanel(this, l_jPanel)
    l_url = jm_getResource_1__hS(jr_classNameOf(this), jr_str(jls_c2e442cfcf67e7fc))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AbstractInputAutomationFactory__uset_helpSet(this, jm_getHelpSet_1__hO(JavaHelpUtil__s_getInstance_0(), l_url))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AbstractInputAutomationFactory__new_2%(p_name%, p_jPanel%)
    Local this%
    AbstractInputAutomationFactory__clinit()
    this = jnew(jcid_AbstractInputAutomationFactory, jsize_AbstractInputAutomationFactory)
    AbstractInputAutomationFactory__init_2(this, p_name, p_jPanel)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AbstractInputAutomationFactory__m_getName_0%(this%)
    Return AbstractInputAutomationFactory__uget_name(this)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationFactory__m_getConfigurationJPanel_0%(this%)
    Return AbstractInputAutomationFactory__uget_jPanel(this)
    Return 0
    Return 0
End Function
Function AbstractInputAutomationFactory__m_getHelpSet_0%(this%)
    Return AbstractInputAutomationFactory__uget_helpSet(this)
    Return 0
    Return 0
End Function
; jstr jls_c2e442cfcf67e7fc "/help/Help.hs"

