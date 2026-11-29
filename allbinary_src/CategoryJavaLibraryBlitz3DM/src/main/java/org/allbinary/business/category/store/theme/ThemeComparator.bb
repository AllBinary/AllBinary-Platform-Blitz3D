; jpackage org.allbinary.business.category.store.theme
; jclass ThemeComparator extends Object implements Comparator
Global ThemeComparator__sinit% = 0
Function ThemeComparator__clinit%()
    If (ThemeComparator__sinit <> 0) Then
        Return 0
    EndIf
    ThemeComparator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function ThemeComparator__initFields%(this%)
    Return 0
    Return 0
End Function
Function ThemeComparator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    ThemeComparator__initFields(this)
    Return 0
    Return 0
End Function
Function ThemeComparator__new_0%()
    Local this%
    ThemeComparator__clinit()
    this = jnew(jcid_ThemeComparator, jsize_ThemeComparator)
    ThemeComparator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ThemeComparator__m_compare_2__pOO%(this%, p_anyType%, p_object2%)
    Local l_anyType%, l_object2%, l_string%, l_string2%
    l_anyType = p_anyType
    l_object2 = p_object2
    l_string = l_anyType
    l_string2 = l_object2
    Return jm_compareTo_1__hS(l_string, l_string2)
    Return 0
    Return 0
End Function

