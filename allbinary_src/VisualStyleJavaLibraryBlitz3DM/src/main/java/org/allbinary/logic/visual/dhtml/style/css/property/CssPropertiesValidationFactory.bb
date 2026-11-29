; jpackage org.allbinary.logic.visual.dhtml.style.css.property
; jclass CssPropertiesValidationFactory extends Object
Global CssPropertiesValidationFactory__sinit% = 0
Function CssPropertiesValidationFactory__clinit%()
    If (CssPropertiesValidationFactory__sinit <> 0) Then
        Return 0
    EndIf
    CssPropertiesValidationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CssPropertiesValidationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CssPropertiesValidationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssPropertiesValidationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CssPropertiesValidationFactory__new_0%()
    Local this%
    CssPropertiesValidationFactory__clinit()
    this = jnew(jcid_CssPropertiesValidationFactory, jsize_CssPropertiesValidationFactory)
    CssPropertiesValidationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssPropertiesValidationFactory__s_getInstance_1__pO%(p_nodeList%)
    Local l_nodeList%, l_propertiesVector%, l_index%, jfirst_N68124%, l_node%, l_cssPropertyValidationInterface%
    CssPropertiesValidationFactory__clinit()
    l_nodeList = p_nodeList
    l_propertiesVector = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N68124 = 1
    Repeat
        If (Not jfirst_N68124) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68124 = 0
        If (Not (l_index < jm_getLength_0(l_nodeList))) Then
            Exit
        EndIf
        l_node = jm_item_1__hI(l_nodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_getNodeName_0(l_node), jgetf_NAME(CssPropertyData__s_getInstance_0())) = 0) Then
            l_cssPropertyValidationInterface = CssPropertyValidationFactory__s_getInstance_1__hO(l_node)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_add_1__hO(l_propertiesVector, l_cssPropertyValidationInterface)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_propertiesVector
    Return 0
    Return 0
End Function
Function CssPropertiesValidationFactory__s_getInstance_1__pO%(p_hashMap%)
    Local l_hashMap%, l_styles%
    CssPropertiesValidationFactory__clinit()
    l_hashMap = p_hashMap
    l_styles = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_styles
    Return 0
    Return 0
End Function

