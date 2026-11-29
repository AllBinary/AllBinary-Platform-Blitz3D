; jpackage org.allbinary.input.motion.button
; jclass TouchButtonFactory extends Object
; jfield TouchButtonFactory LIST list savedList saved
Global TouchButtonFactory__sinit% = 0
Global TouchButtonFactory__sv_SINGLETON% = 0
Function TouchButtonFactory__sget_SINGLETON%()
    TouchButtonFactory__clinit()
    Return TouchButtonFactory__sv_SINGLETON
    Return 0
End Function
Function TouchButtonFactory__sset_SINGLETON%(v%)
    TouchButtonFactory__clinit()
    TouchButtonFactory__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function TouchButtonFactory__clinit%()
    If (TouchButtonFactory__sinit <> 0) Then
        Return 0
    EndIf
    TouchButtonFactory__sinit = 1
    Object__clinit()
    TouchButtonFactory__sv_SINGLETON = TouchButtonFactory__new_0()
    Return 0
    Return 0
End Function
Function TouchButtonFactory__initFields%(this%)
    TouchButtonFactory__uset_LIST(this, jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonFactory__uset_list(this, TouchButtonFactory__uget_LIST(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonFactory__uset_savedList(this, TouchButtonFactory__uget_LIST(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonFactory__uset_saved(this, 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonFactory__s_getInstance_0%()
    TouchButtonFactory__clinit()
    Return TouchButtonFactory__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function TouchButtonFactory__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    TouchButtonFactory__initFields(this)
    Return 0
    Return 0
End Function
Function TouchButtonFactory__new_0%()
    Local this%
    TouchButtonFactory__clinit()
    this = jnew(jcid_TouchButtonFactory, jsize_TouchButtonFactory)
    TouchButtonFactory__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function TouchButtonFactory__m_defaultList_0%(this%)
    TouchButtonFactory__uset_list(this, TouchButtonFactory__uget_LIST(this))
    jm_toggle_2__hZO(this, 0, TouchButtonFactory__uget_LIST(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonFactory__m_toggle_2__pZO%(this%, p_save%, p_list%)
    Local l_save%, l_list%
    l_save = p_save
    l_list = p_list
    If (l_list <> jm_getImmutableInstance_0(BasicArrayListUtil__s_getInstance_0())) Then
        TouchButtonFactory__uset_savedList(this, l_list)
        If (TouchButtonFactory__uget_saved(this) = 0) Then
            TouchButtonFactory__uset_list(this, TouchButtonFactory__uget_savedList(this))
        EndIf
    Else
        If (l_save <> 0) Then
            If (TouchButtonFactory__uget_saved(this) = 0) Then
                TouchButtonFactory__uset_saved(this, 1)
                TouchButtonFactory__uset_savedList(this, TouchButtonFactory__uget_list(this))
                TouchButtonFactory__uset_list(this, TouchButtonFactory__uget_LIST(this))
            Else
            EndIf
        Else
            TouchButtonFactory__uset_list(this, TouchButtonFactory__uget_savedList(this))
            TouchButtonFactory__uset_saved(this, 0)
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function TouchButtonFactory__m_setList_1__pO%(this%, p_list%)
    Local l_list%
    l_list = p_list
    If (l_list = 0) Then
        jthrow(Exception__new_1(jr_str(jls_77db6df8cb3db9d2)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    TouchButtonFactory__uset_list(this, l_list)
    Return 0
    Return 0
End Function
Function TouchButtonFactory__m_getList_0%(this%)
    Return TouchButtonFactory__uget_list(this)
    Return 0
    Return 0
End Function
; jstr jls_77db6df8cb3db9d2 "Null List"

