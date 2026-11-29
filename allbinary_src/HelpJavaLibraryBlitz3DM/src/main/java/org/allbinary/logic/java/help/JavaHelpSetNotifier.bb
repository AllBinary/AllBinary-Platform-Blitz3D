; jpackage org.allbinary.logic.java.help
; jclass JavaHelpSetNotifier extends Object
Global JavaHelpSetNotifier__sinit% = 0
Global JavaHelpSetNotifier__sv_vector% = 0
Function JavaHelpSetNotifier__sget_vector%()
    JavaHelpSetNotifier__clinit()
    Return JavaHelpSetNotifier__sv_vector
    Return 0
End Function
Function JavaHelpSetNotifier__sset_vector%(v%)
    JavaHelpSetNotifier__clinit()
    JavaHelpSetNotifier__sv_vector = v
    Return v
    Return 0
End Function
Function JavaHelpSetNotifier__clinit%()
    If (JavaHelpSetNotifier__sinit <> 0) Then
        Return 0
    EndIf
    JavaHelpSetNotifier__sinit = 1
    Object__clinit()
    JavaHelpSetNotifier__sv_vector = BasicArrayListD__new_0()
    Return 0
    Return 0
End Function
Function JavaHelpSetNotifier__initFields%(this%)
    Return 0
    Return 0
End Function
Function JavaHelpSetNotifier__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    JavaHelpSetNotifier__initFields(this)
    Return 0
    Return 0
End Function
Function JavaHelpSetNotifier__new_0%()
    Local this%
    JavaHelpSetNotifier__clinit()
    this = jnew(jcid_JavaHelpSetNotifier, jsize_JavaHelpSetNotifier)
    JavaHelpSetNotifier__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function JavaHelpSetNotifier__s_get_0%()
    JavaHelpSetNotifier__clinit()
    Return JavaHelpSetNotifier__sget_vector()
    Return 0
    Return 0
End Function
Function JavaHelpSetNotifier__s_isNotified_1__pO%(p_helpSet%)
    Local l_helpSet%, l_isNotified%, l_url%, l_size%, l_urlArray%, l_i%, jfirst_N67186%, l_nextURL%
    JavaHelpSetNotifier__clinit()
    l_helpSet = p_helpSet
    l_isNotified = 0
    l_url = jm_getHelpSetURL_0(l_helpSet)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(JavaHelpSetNotifier__sget_vector())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_urlArray = jm_toArray_0(JavaHelpSetNotifier__sget_vector())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_i = 0
    jfirst_N67186 = 1
    Repeat
        If (Not jfirst_N67186) Then
            l_i = (l_i + 1)
        EndIf
        jfirst_N67186 = 0
        If (Not (l_i < l_size)) Then
            Exit
        EndIf
        l_nextURL = jr_aget(l_urlArray, l_i)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_compareTo_1__hS(jm_toString_0(l_url), jm_toString_0(l_nextURL)) = 0) Then
            l_isNotified = 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_add_1__hO(JavaHelpSetNotifier__sget_vector(), l_url)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_isNotified
    Return 0
    Return 0
End Function

