; jpackage org.allbinary.logic.visual.dhtml.style.css
; jclass CssElementsValidationFactory extends Object
Global CssElementsValidationFactory__sinit% = 0
Function CssElementsValidationFactory__clinit%()
    If (CssElementsValidationFactory__sinit <> 0) Then
        Return 0
    EndIf
    CssElementsValidationFactory__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function CssElementsValidationFactory__initFields%(this%)
    Return 0
    Return 0
End Function
Function CssElementsValidationFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    CssElementsValidationFactory__initFields(this)
    Return 0
    Return 0
End Function
Function CssElementsValidationFactory__new_0%()
    Local this%
    CssElementsValidationFactory__clinit()
    this = jnew(jcid_CssElementsValidationFactory, jsize_CssElementsValidationFactory)
    CssElementsValidationFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function CssElementsValidationFactory__s_getInstance_1__pO%(p_cssElementStyleNodeList%)
    Local l_cssElementStyleNodeList%, l_styles%, l_size%, l_cssElementStyleNode%, l_cssValidationInterface%
    Local l_index%, jfirst_N68173%
    CssElementsValidationFactory__clinit()
    l_cssElementStyleNodeList = p_cssElementStyleNodeList
    l_styles = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_cssElementStyleNodeList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_cssElementStyleNode = 0
    l_cssValidationInterface = 0
    l_index = 0
    jfirst_N68173 = 1
    Repeat
        If (Not jfirst_N68173) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68173 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_cssElementStyleNode = jm_get_1__hI(l_cssElementStyleNodeList, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_cssValidationInterface = CssElementValidationFactory__s_getInstance_1__hO(l_cssElementStyleNode)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_add_1__hO(l_styles, l_cssValidationInterface)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_styles
    Return 0
    Return 0
End Function
Function CssElementsValidationFactory__s_getInstance_1__pO%(p_hashMap%)
    Local l_hashMap%, l_styles%
    CssElementsValidationFactory__clinit()
    l_hashMap = p_hashMap
    l_styles = BasicArrayListD__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_styles
    Return 0
    Return 0
End Function

