; jpackage org.allbinary.logic.util.cache
; jclass BaseCircularPool extends Object
; jfield BaseCircularPool circularIndexUtil OBJECT_ARRAY
Global BaseCircularPool__sinit% = 0
Function BaseCircularPool__clinit%()
    If (BaseCircularPool__sinit <> 0) Then
        Return 0
    EndIf
    BaseCircularPool__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BaseCircularPool__initFields%(this%)
    BaseCircularPool__uset_circularIndexUtil(this, CircularIndexUtil__sget_NULL_CIRCULAR_INDEX_UTIL())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BaseCircularPool__uset_OBJECT_ARRAY(this, jgetf_NULL_OBJECT_ARRAY(NullUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BaseCircularPool__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return BaseCircularPool__initFields(this)
    Return 0
End Function
Function BaseCircularPool__new_0%()
    Local this%
    BaseCircularPool__clinit()
    this = jnew(jcid_BaseCircularPool, jsize_BaseCircularPool)
    BaseCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BaseCircularPool__m_getNextInstance_0%(this%)
    Local l_anyType%
    l_anyType = jr_aget(BaseCircularPool__uget_OBJECT_ARRAY(this), jm_getIndex_0(BaseCircularPool__uget_circularIndexUtil(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_next_0(BaseCircularPool__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_anyType
    Return 0
    Return 0
End Function
Function BaseCircularPool__m_init_1__pO%(this%, p_allBinaryObjectFactoryInterface%)
    Local l_allBinaryObjectFactoryInterface%, l_size%, l_index%, jfirst_N66710%
    l_allBinaryObjectFactoryInterface = p_allBinaryObjectFactoryInterface
    jm_setIndex_1__hI(BaseCircularPool__uget_circularIndexUtil(this), 0)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_getSize_0(BaseCircularPool__uget_circularIndexUtil(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N66710 = 1
    Repeat
        If (Not jfirst_N66710) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N66710 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        jr_aset(BaseCircularPool__uget_OBJECT_ARRAY(this), l_index, jm_getInstance_0(l_allBinaryObjectFactoryInterface))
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
Function BaseCircularPool__m_getInstance_1__pI%(this%, p_index%)
    Local l_index%
    l_index = p_index
    Return jr_aget(BaseCircularPool__uget_OBJECT_ARRAY(this), l_index)
    Return 0
    Return 0
End Function

