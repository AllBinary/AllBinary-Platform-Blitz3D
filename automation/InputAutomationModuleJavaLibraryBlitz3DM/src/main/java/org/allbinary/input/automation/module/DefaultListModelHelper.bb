; jpackage org.allbinary.input.automation.module
; jclass DefaultListModelHelper extends Object
; jfield DefaultListModelHelper defaultListModel vector
Global DefaultListModelHelper__sinit% = 0
Function DefaultListModelHelper__clinit%()
    If (DefaultListModelHelper__sinit <> 0) Then
        Return 0
    EndIf
    DefaultListModelHelper__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function DefaultListModelHelper__initFields%(this%)
    Return 0
    Return 0
End Function
Function DefaultListModelHelper__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    DefaultListModelHelper__initFields(this)
    DefaultListModelHelper__uset_vector(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    DefaultListModelHelper__uset_defaultListModel(this, DefaultListModel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DefaultListModelHelper__new_0%()
    Local this%
    DefaultListModelHelper__clinit()
    this = jnew(jcid_DefaultListModelHelper, jsize_DefaultListModelHelper)
    DefaultListModelHelper__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function DefaultListModelHelper__m_initDefaultModelList_0%(this%)
    Local l_size%, l_index%, jfirst_N67593%, l_moduleName%
    DefaultListModelHelper__uset_defaultListModel(this, DefaultListModel__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(DefaultListModelHelper__uget_vector(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N67593 = 1
    Repeat
        If (Not jfirst_N67593) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N67593 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_moduleName = jm_get_1__hI(DefaultListModelHelper__uget_vector(this), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addElement_1__hS(DefaultListModelHelper__uget_defaultListModel(this), l_moduleName)
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DefaultListModelHelper__m_getListModel_0%(this%)
    Return DefaultListModelHelper__uget_defaultListModel(this)
    Return 0
    Return 0
End Function
Function DefaultListModelHelper__m_add_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    jm_add_1__hS(DefaultListModelHelper__uget_vector(this), l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function DefaultListModelHelper__m_remove_1__pS%(this%, p_string%)
    Local l_string%
    l_string = p_string
    jm_remove_1__hS(DefaultListModelHelper__uget_vector(this), l_string)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

