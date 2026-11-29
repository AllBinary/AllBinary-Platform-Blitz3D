; jpackage org.allbinary.logic.control.sort
; jclass StringComparator extends Object implements Comparator
Global StringComparator__sinit% = 0
Function StringComparator__clinit%()
    If (StringComparator__sinit <> 0) Then
        Return 0
    EndIf
    StringComparator__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function StringComparator__initFields%(this%)
    Return 0
    Return 0
End Function
Function StringComparator__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    StringComparator__initFields(this)
    Return 0
    Return 0
End Function
Function StringComparator__new_0%()
    Local this%
    StringComparator__clinit()
    this = jnew(jcid_StringComparator, jsize_StringComparator)
    StringComparator__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function StringComparator__m_compare_2__pOO%(this%, p_anyType%, p_object2%)
    Local l_anyType%, l_object2%, l_string%, l_string2%
    l_anyType = p_anyType
    l_object2 = p_object2
    l_string = l_anyType
    l_string2 = l_object2
    Return jm_compareTo_1__hS(l_string, l_string2)
    Return 0
    Return 0
End Function

