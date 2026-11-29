; jpackage org.allbinary.logic.util.event
; jclass AllBinaryEventCircularPool extends BaseCircularPool
Global AllBinaryEventCircularPool__sinit% = 0
Function AllBinaryEventCircularPool__clinit%()
    If (AllBinaryEventCircularPool__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryEventCircularPool__sinit = 1
    BaseCircularPool__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryEventCircularPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryEventCircularPool__init_1%(this%, p_max%)
    Local l_max%
    l_max = p_max
    BaseCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryEventCircularPool__initFields(this)
    AllBinaryEventCircularPool__uset_OBJECT_ARRAY(this, jr_newArray(l_max))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryEventCircularPool__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(l_max))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function AllBinaryEventCircularPool__new_1%(p_max%)
    Local this%
    AllBinaryEventCircularPool__clinit()
    this = jnew(jcid_AllBinaryEventCircularPool, jsize_AllBinaryEventCircularPool)
    AllBinaryEventCircularPool__init_1(this, p_max)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryEventCircularPool__m_initAllBinaryEventCircularPool_1__pO%(this%, p_allBinaryEventObjectFactoryInterface%)
    Local l_allBinaryEventObjectFactoryInterface%, l_size%, l_index%, jfirst_N66057%
    l_allBinaryEventObjectFactoryInterface = p_allBinaryEventObjectFactoryInterface
    jm_setIndex_1__hI(AllBinaryEventCircularPool__uget_circularIndexUtil(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_getSize_0(AllBinaryEventCircularPool__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66057 = 1
    Repeat
        If (Not jfirst_N66057) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66057 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(AllBinaryEventCircularPool__uget_OBJECT_ARRAY(this), l_index, jm_getInstance_0(l_allBinaryEventObjectFactoryInterface))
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

