; jpackage org.allbinary.game.configuration.persistance
; jclass BasicPersitance extends Object
; jfield BasicPersitance logUtil commonStrings persistanceStrings platformRecordIdUtil recordId valueList idList
Global BasicPersitance__sinit% = 0
Function BasicPersitance__clinit%()
    If (BasicPersitance__sinit <> 0) Then
        Return 0
    EndIf
    BasicPersitance__sinit = 1
    Object__clinit()
    Return 0
    Return 0
End Function
Function BasicPersitance__initFields%(this%)
    BasicPersitance__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPersitance__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPersitance__uset_persistanceStrings(this, PersistanceStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPersitance__uset_platformRecordIdUtil(this, PlatformRecordIdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPersitance__uset_valueList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPersitance__uset_idList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPersitance__init_1%(this%, p_recordId%)
    Local l_recordId%
    l_recordId = p_recordId
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    BasicPersitance__initFields(this)
    BasicPersitance__uset_recordId(this, l_recordId)
    Return 0
    Return 0
End Function
Function BasicPersitance__new_1%(p_recordId%)
    Local this%
    BasicPersitance__clinit()
    this = jnew(jcid_BasicPersitance, jsize_BasicPersitance)
    BasicPersitance__init_1(this, p_recordId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function BasicPersitance__m_deleteRecoreStore_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    RecordStore__s_deleteRecordStore_1__hO(jm_getRecordId_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPersitance__m_deleteAll_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, l_size%, l_index%, jfirst_N69509%, l_integer%
    l_abeClientInformation = p_abeClientInformation
    l_size = jm_size_0(BasicPersitance__uget_idList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N69509 = 1
    Repeat
        If (Not jfirst_N69509) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N69509 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_integer = jr_aget(jgetf_objectArray(BasicPersitance__uget_idList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_2__hOI__xAbeClientInformationInterface_int(this, l_abeClientInformation, jm_intValue_0(l_integer))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPersitance__m_delete_2__pOI%(this%, p_abeClientInformation%, p_deleteId%)
    Local l_abeClientInformation%, l_deleteId%, l_recordStore%, jt_0%, l_e%, jsave_N69820%
    l_abeClientInformation = p_abeClientInformation
    l_deleteId = p_deleteId
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        jm_putF_3__hSOS(BasicPersitance__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jgetf_DELETING_WITH_ID(BasicPersitance__uget_persistanceStrings(this))), l_deleteId)), this, jgetf_delete(BasicPersitance__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_recordStore = RecordStore__s_openRecordStore_2__hOZ(jm_getRecordId_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation), 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_deleteRecord_1__hI(l_recordStore, l_deleteId)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N69820 = jexc
    jexc = 0
    If (l_recordStore <> 0) Then
        PreLogUtil__s_put_3__hSOS(jgetf_CLOSING_RECORDSTORE(BasicPersitance__uget_persistanceStrings(this)), this, jgetf_delete(BasicPersitance__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_closeRecordStore_0(l_recordStore)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N69820
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function BasicPersitance__m_getRecordId_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    Return jm_getRecordId_2__hOS__xAbeClientInformationInterface_String(BasicPersitance__uget_platformRecordIdUtil(this), l_abeClientInformation, BasicPersitance__uget_recordId(this))
    Return 0
    Return 0
End Function
Function BasicPersitance__m_getList_0%(this%)
    Return BasicPersitance__uget_valueList(this)
    Return 0
    Return 0
End Function
Function BasicPersitance__m_getIds_0%(this%)
    Return BasicPersitance__uget_idList(this)
    Return 0
    Return 0
End Function
Function BasicPersitance__m_clear_0%(this%)
    jm_clear_0(BasicPersitance__uget_valueList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_clear_0(BasicPersitance__uget_idList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

