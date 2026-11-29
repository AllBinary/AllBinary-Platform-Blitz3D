; jpackage org.allbinary.layer
; jclass AllBinaryLayerCircularPool extends BaseCircularPool
Global AllBinaryLayerCircularPool__sinit% = 0
Function AllBinaryLayerCircularPool__clinit%()
    If (AllBinaryLayerCircularPool__sinit <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerCircularPool__sinit = 1
    BaseCircularPool__clinit()
    Return 0
    Return 0
End Function
Function AllBinaryLayerCircularPool__initFields%(this%)
    Return 0
    Return 0
End Function
Function AllBinaryLayerCircularPool__init_0%(this%)
    BaseCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerCircularPool__initFields(this)
    Return 0
    Return 0
End Function
Function AllBinaryLayerCircularPool__new_0%()
    Local this%
    AllBinaryLayerCircularPool__clinit()
    this = jnew(jcid_AllBinaryLayerCircularPool, jsize_AllBinaryLayerCircularPool)
    AllBinaryLayerCircularPool__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function AllBinaryLayerCircularPool__m_initAllBinaryLayerCircularPool_2__pOI%(this%, p_allbinaryLayerFactoryInterface%, p_total%)
    Local l_allbinaryLayerFactoryInterface%, l_total%, l_localIndex%, jfirst_N66933%
    l_allbinaryLayerFactoryInterface = p_allbinaryLayerFactoryInterface
    l_total = p_total
    AllBinaryLayerCircularPool__uset_circularIndexUtil(this, CircularIndexUtil__s_createInstance_1__hI(l_total))
    If (jexc <> 0) Then
        Return 0
    EndIf
    AllBinaryLayerCircularPool__uset_OBJECT_ARRAY(this, jr_newArray(l_total))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_localIndex = 0
    jfirst_N66933 = 1
    Repeat
        If (Not jfirst_N66933) Then
            l_localIndex = (l_localIndex + 1)
        EndIf
        jfirst_N66933 = 0
        If (Not (l_localIndex < l_total)) Then
            Exit
        EndIf
        jr_aset(AllBinaryLayerCircularPool__uget_OBJECT_ARRAY(this), l_localIndex, jm_getInstance_0(l_allbinaryLayerFactoryInterface))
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

