; jpackage org.allbinary.logic.io.file.visitor
; jclass BooleanFileVisitor extends Object implements VisitorInterface
; jfield BooleanFileVisitor commonStrings filterStringBasicArrayList
Global BooleanFileVisitor__sinit% = 0
Function BooleanFileVisitor__clinit%()
    If (BooleanFileVisitor__sinit <> 0) Then
        Return 0
    EndIf
    BooleanFileVisitor__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BooleanFileVisitor__initFields%(this%)
    BooleanFileVisitor__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BooleanFileVisitor__init_1%(this%, p_filterStringBasicArrayList%)
    Local l_filterStringBasicArrayList%
    l_filterStringBasicArrayList = p_filterStringBasicArrayList
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BooleanFileVisitor__initFields(this)
    jm_setFilterStringBasicArrayList_1__hO(this, l_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    PreLogUtil__s_put_3__hSOS(jr_concat(jr_str(jls_878b21042e924440), jm_toString_0(jm_getFilterStringBasicArrayList_0(this))), this, jgetf_CONSTRUCTOR(BooleanFileVisitor__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BooleanFileVisitor__new_1%(p_filterStringBasicArrayList%)
    Local this%
    BooleanFileVisitor__clinit()
    this = jnew(jcid_BooleanFileVisitor, jsize_BooleanFileVisitor)
    BooleanFileVisitor__init_1(this, p_filterStringBasicArrayList)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BooleanFileVisitor__m_visit_1__pO%(this%, p_anyType%)
    Local l_anyType%
    l_anyType = p_anyType
    Return jm_visit_1__hO(this, l_anyType)
    Return 0
    Return 0
End Function
Function BooleanFileVisitor__m_visit_1__pO%(this%, p_file%)
    Local l_file%, l_list%, l_size%, l_nextFileFilterString%, l_index%, jfirst_N68408%
    l_file = p_file
    l_list = jm_getFilterStringBasicArrayList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_nextFileFilterString = 0
    l_index = 0
    jfirst_N68408 = 1
    Repeat
        If (Not jfirst_N68408) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N68408 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_nextFileFilterString = jm_get_1__hI(l_list, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_booleanValue_0(jm_visit_2__hOS(this, l_file, l_nextFileFilterString)) <> 0) Then
            Return 1
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
    Return 0
End Function
Function BooleanFileVisitor__m_getFilterStringBasicArrayList_0%(this%)
    Return BooleanFileVisitor__uget_filterStringBasicArrayList(this)
    Return 0
    Return 0
End Function
Function BooleanFileVisitor__m_setFilterStringBasicArrayList_1__pO%(this%, p_filterStringBasicArrayList%)
    Local l_filterStringBasicArrayList%
    l_filterStringBasicArrayList = p_filterStringBasicArrayList
    BooleanFileVisitor__uset_filterStringBasicArrayList(this, l_filterStringBasicArrayList)
    Return 0
    Return 0
End Function
Function BooleanFileVisitor__m_visit_2__pOS%(this%, p_file%, p_fileNameString%)
    Local l_file%, l_fileNameString%
    l_file = p_file
    l_fileNameString = p_fileNameString
    Return 0
    Return 0
    Return 0
End Function
; jstr jls_878b21042e924440 "Filter BasicArrayList: "

