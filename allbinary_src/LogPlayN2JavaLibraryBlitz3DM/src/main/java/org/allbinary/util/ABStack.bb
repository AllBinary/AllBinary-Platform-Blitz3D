; jpackage org.allbinary.util
; jclass ABStack extends Stack
Global ABStack__sinit% = 0
Function ABStack__clinit%()
    If (ABStack__sinit <> 0) Then
        Return 0
    EndIf
    ABStack__sinit = 1
    Stack__clinit()
    Return 0
    Return 0
End Function
Function ABStack__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABStack__init_0%(this%)
    Stack__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABStack__initFields(this)
    Return 0
End Function
Function ABStack__new_0%()
    Local this%
    ABStack__clinit()
    this = jnew(jcid_ABStack, jsize_ABStack)
    ABStack__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABStack__m_push_1__pO%(this%, p_item%)
    Local l_item%
    l_item = p_item
    Return Stack__m_push_1__hO(this, l_item)
    Return 0
    Return 0
End Function
Function ABStack__m_pop_0%(this%)
    Return Stack__m_pop_0(this)
    Return 0
    Return 0
End Function
Function ABStack__m_peek_0%(this%)
    Return Stack__m_peek_0(this)
    Return 0
    Return 0
End Function
Function ABStack__m_empty_0%(this%)
    Return Stack__m_empty_0(this)
    Return 0
    Return 0
End Function
Function ABStack__m_search_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return Stack__m_search_1__hO(this, l_obj)
    Return 0
    Return 0
End Function
Function ABStack__m_removeElement_1__pO%(this%, p_obj%)
    Local l_obj%
    l_obj = p_obj
    Return Stack__m_removeElement_1__hO(this, l_obj)
    Return 0
    Return 0
End Function

