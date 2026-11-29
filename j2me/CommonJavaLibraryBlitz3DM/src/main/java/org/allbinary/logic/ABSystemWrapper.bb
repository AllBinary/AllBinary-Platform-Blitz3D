; jpackage org.allbinary.logic
; jclass ABSystemWrapper extends Object
Global ABSystemWrapper__sinit% = 0
Global ABSystemWrapper__sv_instance% = 0
Function ABSystemWrapper__sget_instance%()
    ABSystemWrapper__clinit()
    Return ABSystemWrapper__sv_instance
    Return 0
End Function
Function ABSystemWrapper__sset_instance%(v%)
    ABSystemWrapper__clinit()
    ABSystemWrapper__sv_instance = v
    Return v
    Return 0
End Function
Function ABSystemWrapper__clinit%()
    If (ABSystemWrapper__sinit <> 0) Then
        Return 0
    EndIf
    ABSystemWrapper__sinit = 1
    Object__clinit()
    ABSystemWrapper__sv_instance = ABSystemWrapper__new_0()
    Return 0
    Return 0
End Function
Function ABSystemWrapper__initFields%(this%)
    Return 0
    Return 0
End Function
Function ABSystemWrapper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return ABSystemWrapper__initFields(this)
    Return 0
End Function
Function ABSystemWrapper__new_0%()
    Local this%
    ABSystemWrapper__clinit()
    this = jnew(jcid_ABSystemWrapper, jsize_ABSystemWrapper)
    ABSystemWrapper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function ABSystemWrapper__s_getInstance_0%()
    ABSystemWrapper__clinit()
    Return ABSystemWrapper__sget_instance()
    Return 0
    Return 0
End Function
Function ABSystemWrapper__m_arraycopy_5__pOIOII%(this%, p_src%, p_srcPos%, p_dest%, p_destPos%, p_length%)
    Local l_src%, l_srcPos%, l_dest%, l_destPos%, l_length%
    l_src = p_src
    l_srcPos = p_srcPos
    l_dest = p_dest
    l_destPos = p_destPos
    l_length = p_length
    jr_arraycopy(l_src, l_srcPos, l_dest, l_destPos, l_length)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function ABSystemWrapper__m_currentTimeMillis_0%(this%)
    Return System__s_currentTimeMillis_0()
    Return 0
    Return 0
End Function

