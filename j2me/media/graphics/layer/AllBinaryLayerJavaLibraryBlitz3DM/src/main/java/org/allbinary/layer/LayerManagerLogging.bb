; jpackage org.allbinary.layer
; jclass LayerManagerLogging extends LayerManagerLoggingBase
; jfield LayerManagerLogging logUtil stringBuilder APPEND APPEND_ _AT_ ATTEMPT_REMOVE_ REMOVE_ REMOVE DID_NOT_REMOVE CLEAR
Global LayerManagerLogging__sinit% = 0
Global LayerManagerLogging__sv_instance% = 0
Function LayerManagerLogging__sget_instance%()
    LayerManagerLogging__clinit()
    Return LayerManagerLogging__sv_instance
    Return 0
End Function
Function LayerManagerLogging__sset_instance%(v%)
    LayerManagerLogging__clinit()
    LayerManagerLogging__sv_instance = v
    Return v
    Return 0
End Function
Global LayerManagerLogging__sv_removeFailed% = 0
Function LayerManagerLogging__sget_removeFailed%()
    LayerManagerLogging__clinit()
    Return LayerManagerLogging__sv_removeFailed
    Return 0
End Function
Function LayerManagerLogging__sset_removeFailed%(v%)
    LayerManagerLogging__clinit()
    LayerManagerLogging__sv_removeFailed = v
    Return v
    Return 0
End Function
Function LayerManagerLogging__clinit%()
    If (LayerManagerLogging__sinit <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__sinit = 1
    LayerManagerLoggingBase__clinit()
    LayerManagerLogging__sv_instance = LayerManagerLogging__new_0()
    LayerManagerLogging__sv_removeFailed = 0
    Return 0
    Return 0
End Function
Function LayerManagerLogging__initFields%(this%)
    LayerManagerLogging__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__uset_stringBuilder(this, StringMaker__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__uset_APPEND(this, jr_str(jls_9516dfb15f51c7ee))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__uset_APPEND_(this, jr_str(jls_7e25def2a1637f74))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__uset__AT_(this, jr_str(jls_0098181021c1f0f8))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__uset_ATTEMPT_REMOVE_(this, jr_str(jls_71f101fae9f408ca))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__uset_REMOVE_(this, jr_str(jls_20b2105654b231c1))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__uset_REMOVE(this, jr_str(jls_0f6969d7052da926))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__uset_DID_NOT_REMOVE(this, jr_str(jls_55830cc64799d407))
    If (jexc <> 0) Then
        Return 0
    EndIf
    LayerManagerLogging__uset_CLEAR(this, jr_str(jls_3d0e84bcd07da6a6))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerLogging__init_0%(this%)
    LayerManagerLoggingBase__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return LayerManagerLogging__initFields(this)
    Return 0
End Function
Function LayerManagerLogging__new_0%()
    Local this%
    LayerManagerLogging__clinit()
    this = jnew(jcid_LayerManagerLogging, jsize_LayerManagerLogging)
    LayerManagerLogging__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function LayerManagerLogging__s_getInstance_0%()
    LayerManagerLogging__clinit()
    Return LayerManagerLogging__sget_instance()
    Return 0
    Return 0
End Function
Function LayerManagerLogging__m_append_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    jm_delete_2__hII(LayerManagerLogging__uget_stringBuilder(this), 0, jm_length_0(LayerManagerLogging__uget_stringBuilder(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(LayerManagerLogging__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(LayerManagerLogging__uget_stringBuilder(this), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this)), LayerManagerLogging__uget_APPEND_(this)), jm_getName_0(l_layerInterface))), this, LayerManagerLogging__uget_APPEND(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerLogging__m_appendAt_2__pOI%(this%, p_layerInterface%, p_index%)
    Local l_layerInterface%, l_index%
    l_layerInterface = p_layerInterface
    l_index = p_index
    jm_delete_2__hII(LayerManagerLogging__uget_stringBuilder(this), 0, jm_length_0(LayerManagerLogging__uget_stringBuilder(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(LayerManagerLogging__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(LayerManagerLogging__uget_stringBuilder(this), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this)), LayerManagerLogging__uget_APPEND_(this)), jm_getName_0(l_layerInterface)), LayerManagerLogging__uget__AT_(this)), l_index)), this, LayerManagerLogging__uget_APPEND(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerLogging__m_remove_1__pO%(this%, p_layerInterface%)
    Local l_layerInterface%
    l_layerInterface = p_layerInterface
    If (l_layerInterface = 0) Then
        jm_delete_2__hII(LayerManagerLogging__uget_stringBuilder(this), 0, jm_length_0(LayerManagerLogging__uget_stringBuilder(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(LayerManagerLogging__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(LayerManagerLogging__uget_stringBuilder(this), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this)), LayerManagerLogging__uget_ATTEMPT_REMOVE_(this)), jm_toString_1__hO__xAllBinaryLayer(StringUtil__s_getInstance_0(), l_layerInterface))), this, LayerManagerLogging__uget_REMOVE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jm_delete_2__hII(LayerManagerLogging__uget_stringBuilder(this), 0, jm_length_0(LayerManagerLogging__uget_stringBuilder(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(LayerManagerLogging__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(LayerManagerLogging__uget_stringBuilder(this), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this)), LayerManagerLogging__uget_ATTEMPT_REMOVE_(this)), jm_getName_0(l_layerInterface))), this, LayerManagerLogging__uget_REMOVE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerLogging__m_removeResult_3__pOOZ%(this%, p_layerManager%, p_layerInterface%, p_result%)
    Local l_layerManager%, l_layerInterface%, l_result%
    l_layerManager = p_layerManager
    l_layerInterface = p_layerInterface
    l_result = p_result
    If (l_layerInterface = 0) Then
        jm_delete_2__hII(LayerManagerLogging__uget_stringBuilder(this), 0, jm_length_0(LayerManagerLogging__uget_stringBuilder(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(LayerManagerLogging__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(LayerManagerLogging__uget_stringBuilder(this), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this)), LayerManagerLogging__uget_REMOVE_(this)), jm_toString_1__hO__xAllBinaryLayer(StringUtil__s_getInstance_0(), l_layerInterface))), this, LayerManagerLogging__uget_REMOVE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
    ElseIf (l_result <> 0) Then
        If (LayerManagerLogging__sget_removeFailed() <> 0) Then
            jm_delete_2__hII(LayerManagerLogging__uget_stringBuilder(this), 0, jm_length_0(LayerManagerLogging__uget_stringBuilder(this)))
            If (jexc <> 0) Then
                Return 0
            EndIf
            jm_putF_3__hSOS(LayerManagerLogging__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(LayerManagerLogging__uget_stringBuilder(this), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this)), LayerManagerLogging__uget_REMOVE_(this)), jm_getName_0(l_layerInterface))), this, LayerManagerLogging__uget_REMOVE(this))
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    Else
        jm_delete_2__hII(LayerManagerLogging__uget_stringBuilder(this), 0, jm_length_0(LayerManagerLogging__uget_stringBuilder(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(LayerManagerLogging__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_appendint_1__hI(LayerManagerLogging__uget_stringBuilder(this), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this)), LayerManagerLogging__uget_DID_NOT_REMOVE(this)), jm_getName_0(l_layerInterface))), this, LayerManagerLogging__uget_REMOVE(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        LayerManagerLogging__sset_removeFailed(1)
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerLogging__m_log_1__pO%(this%, p_layerManager%)
    Local l_layerManager%, l_size%, l_commonSeps%, l_allBinaryLayer%, l_index%, jfirst_N72946%
    l_layerManager = p_layerManager
    jm_delete_2__hII(LayerManagerLogging__uget_stringBuilder(this), 0, jm_length_0(LayerManagerLogging__uget_stringBuilder(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_getSize_0(l_layerManager)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_commonSeps = CommonSeps__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_append_1__hS(LayerManagerLogging__uget_stringBuilder(this), Integer__s_toHexString_1__hI(jm_hashCode_1__hO__xLayerManager(TsUtil__s_getInstance_0(), l_layerManager))), jgetf_COLON_SEP(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(jm_appendint_1__hI(LayerManagerLogging__uget_stringBuilder(this), l_size), jgetf_COLON_SEP(l_commonSeps))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_allBinaryLayer = 0
    l_index = 0
    jfirst_N72946 = 1
    Repeat
        If (Not jfirst_N72946) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72946 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_allBinaryLayer = (jm_getLayerAt_1__hI(l_layerManager, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(jm_append_1__hS(LayerManagerLogging__uget_stringBuilder(this), jm_getName_0(l_allBinaryLayer)), jgetf_COMMA(l_commonSeps))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(LayerManagerLogging__uget_logUtil(this), jm_toString_0(LayerManagerLogging__uget_stringBuilder(this)), this, LayerManagerLogging__uget_REMOVE(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function LayerManagerLogging__m_clear_0%(this%)
    jm_delete_2__hII(LayerManagerLogging__uget_stringBuilder(this), 0, jm_length_0(LayerManagerLogging__uget_stringBuilder(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_putF_3__hSOS(LayerManagerLogging__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_appendint_1__hI(LayerManagerLogging__uget_stringBuilder(this), jm_hashCode_1__hO(TsUtil__s_getInstance_0(), this)), LayerManagerLogging__uget_CLEAR(this))), this, LayerManagerLogging__uget_CLEAR(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_0098181021c1f0f8 " at: "
; jstr jls_0f6969d7052da926 "remove"
; jstr jls_20b2105654b231c1 " Remove: "
; jstr jls_3d0e84bcd07da6a6 " Clear List"
; jstr jls_55830cc64799d407 " Did not remove: "
; jstr jls_71f101fae9f408ca " Remove Attempt: "
; jstr jls_7e25def2a1637f74 " append: "
; jstr jls_9516dfb15f51c7ee "append"

