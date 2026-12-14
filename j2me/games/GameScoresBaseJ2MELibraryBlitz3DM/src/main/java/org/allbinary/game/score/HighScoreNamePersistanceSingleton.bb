; jpackage org.allbinary.game.score
; jclass HighScoreNamePersistanceSingleton extends Object
; jfield HighScoreNamePersistanceSingleton logUtil tsUtil commonStrings platformRecordIdUtil RECORD_ID name nameBasicArrayList
Global HighScoreNamePersistanceSingleton__sinit% = 0
Global HighScoreNamePersistanceSingleton__sv_SINGLETON% = 0
Function HighScoreNamePersistanceSingleton__sget_SINGLETON%()
    HighScoreNamePersistanceSingleton__clinit()
    Return HighScoreNamePersistanceSingleton__sv_SINGLETON
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__sset_SINGLETON%(v%)
    HighScoreNamePersistanceSingleton__clinit()
    HighScoreNamePersistanceSingleton__sv_SINGLETON = v
    Return v
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__clinit%()
    If (HighScoreNamePersistanceSingleton__sinit <> 0) Then
        Return 0
    EndIf
    HighScoreNamePersistanceSingleton__sinit = 1
    Object__clinit()
    HighScoreNamePersistanceSingleton__sv_SINGLETON = HighScoreNamePersistanceSingleton__new_0()
    Return 0
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__initFields%(this%)
    HighScoreNamePersistanceSingleton__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreNamePersistanceSingleton__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreNamePersistanceSingleton__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreNamePersistanceSingleton__uset_platformRecordIdUtil(this, PlatformRecordIdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreNamePersistanceSingleton__uset_RECORD_ID(this, jr_str(jls_3d0f6b1287188007))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreNamePersistanceSingleton__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    HighScoreNamePersistanceSingleton__uset_nameBasicArrayList(this, BasicArrayListD__new_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__init_0%(this%)
    Object__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HighScoreNamePersistanceSingleton__initFields(this)
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__new_0%()
    Local this%
    HighScoreNamePersistanceSingleton__clinit()
    this = jnew(jcid_HighScoreNamePersistanceSingleton, jsize_HighScoreNamePersistanceSingleton)
    HighScoreNamePersistanceSingleton__init_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__s_getInstance_0%()
    HighScoreNamePersistanceSingleton__clinit()
    Return HighScoreNamePersistanceSingleton__sget_SINGLETON()
    Return 0
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__m_clear_0%(this%)
    HighScoreNamePersistanceSingleton__uset_name(this, jgetf_EMPTY_STRING(StringUtil__s_getInstance_0()))
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__m_deleteAll_2__pOO%(this%, p_abeClientInformation%, p_gameInfo%)
    Local l_abeClientInformation%, l_gameInfo%, l_size%, l_index%, jfirst_N72793%, l_integer%
    l_abeClientInformation = p_abeClientInformation
    l_gameInfo = p_gameInfo
    l_size = jm_size_0(HighScoreNamePersistanceSingleton__uget_nameBasicArrayList(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N72793 = 1
    Repeat
        If (Not jfirst_N72793) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N72793 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_integer = jr_aget(jgetf_objectArray(HighScoreNamePersistanceSingleton__uget_nameBasicArrayList(this)), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_delete_3__hOOI__xAbeClientInformationInterface_GameInfo_int(this, l_abeClientInformation, l_gameInfo, jm_intValue_0(l_integer))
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
Function HighScoreNamePersistanceSingleton__m_getRecordId_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    Return jm_getRecordId_2__hOS__xAbeClientInformationInterface_String(HighScoreNamePersistanceSingleton__uget_platformRecordIdUtil(this), l_abeClientInformation, HighScoreNamePersistanceSingleton__uget_RECORD_ID(this))
    Return 0
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__m_delete_3__pOOI%(this%, p_abeClientInformation%, p_gameInfo%, p_deleteId%)
    Local l_abeClientInformation%, l_gameInfo%, l_deleteId%, l_recordStore%, jt_0%, l_e%, jsave_N73241%
    l_abeClientInformation = p_abeClientInformation
    l_gameInfo = p_gameInfo
    l_deleteId = p_deleteId
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        jm_putF_3__hSOS(HighScoreNamePersistanceSingleton__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_c81301ad8d9c1398)), l_deleteId)), this, jgetf_delete(HighScoreNamePersistanceSingleton__uget_commonStrings(this)))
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
    jsave_N73241 = jexc
    jexc = 0
    If (l_recordStore <> 0) Then
        PreLogUtil__s_put_3__hSOS(jr_str(jls_2f956cbbdb85d549), this, jgetf_delete(HighScoreNamePersistanceSingleton__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_closeRecordStore_0(l_recordStore)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73241
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__m_getIds_0%(this%)
    Return HighScoreNamePersistanceSingleton__uget_nameBasicArrayList(this)
    Return 0
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__m_load_2__pOO%(this%, p_abeClientInformation%, p_gameInfo%)
    Local l_abeClientInformation%, l_gameInfo%, l_recordStore%, l_LOADING_ID%, l_recordEnum%
    Local l_smallIntegerSingletonFactory%, l_recordAsBytes%, l_byteArrayInputStream%, l_inputStream%
    Local l_id%, jt_0%, l_e%, jsave_N73788%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_gameInfo = p_gameInfo
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        If (HighScoreNamePersistanceSingleton__uget_name(this) = jgetf_EMPTY_STRING(StringUtil__s_getInstance_0())) Then
            l_LOADING_ID = jr_str(jls_abdba8b3292c7f9a)
            l_recordStore = RecordStore__s_openRecordStore_2__hOZ(jm_getRecordId_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation), 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_recordEnum = jm_enumerateRecords_3__hUUZ(l_recordStore, NullRecordFilter__sget_NULL_RECORD_FILTER(), NullRecordComparator__sget_NULL_RECORD_COMPARATOR(), 1)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
            If (jexc <> 0) Then
                Exit
            EndIf
            l_recordAsBytes = 0
            l_byteArrayInputStream = 0
            l_inputStream = 0
            While (jm_hasNextElement_0(l_recordEnum) <> 0)
                l_id = jm_nextRecordId_0(l_recordEnum)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_putF_3__hSOS(HighScoreNamePersistanceSingleton__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), l_LOADING_ID), l_id)), this, jgetf_LOAD(HighScoreNamePersistanceSingleton__uget_commonStrings(this)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_recordAsBytes = jm_getRecord_2__hOI__xRecordStore_int(HighScoreNamePersistanceSingleton__uget_tsUtil(this), l_recordStore, l_id)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_byteArrayInputStream = ByteArrayInputStream__new_1(l_recordAsBytes)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_inputStream = DataInputStream__new_1(l_byteArrayInputStream)
                If (jexc <> 0) Then
                    Exit
                EndIf
                While (jm_available_0(l_inputStream) > 0)
                    HighScoreNamePersistanceSingleton__uset_name(this, jm_readUTF_0(l_inputStream))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Wend
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hU(HighScoreNamePersistanceSingleton__uget_nameBasicArrayList(this), jm_getAt_1__hI(l_smallIntegerSingletonFactory, l_id))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Wend
            If (jexc <> 0) Then
                Exit
            EndIf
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
        jm_save_3__hOOS__xAbeClientInformationInterface_GameInfo_String(this, l_abeClientInformation, l_gameInfo, HighScoreNamePersistanceSingleton__uget_name(this))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_putF_3__hSOS(HighScoreNamePersistanceSingleton__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_EXCEPTION_LABEL(HighScoreNamePersistanceSingleton__uget_commonStrings(this))), jm_getStackTrace_1__hU(ExceptionUtil__s_getInstance_0(), l_e))), this, jgetf_LOAD(HighScoreNamePersistanceSingleton__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N73788 = jexc
    jexc = 0
    Repeat
        If (l_recordStore <> 0) Then
            PreLogUtil__s_put_3__hSOS(jr_str(jls_2f956cbbdb85d549), this, jgetf_LOAD(HighScoreNamePersistanceSingleton__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_closeRecordStore_0(l_recordStore)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_RecordStoreException))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(HighScoreNamePersistanceSingleton__uget_logUtil(this), jgetf_EXCEPTION(HighScoreNamePersistanceSingleton__uget_commonStrings(this)), this, jgetf_LOAD(HighScoreNamePersistanceSingleton__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73788
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return HighScoreNamePersistanceSingleton__uget_name(this)
    Return 0
    Return 0
End Function
Function HighScoreNamePersistanceSingleton__m_save_3__pOOS%(this%, p_abeClientInformation%, p_gameInfo%, p_name%)
    Local l_abeClientInformation%, l_gameInfo%, l_name%, l_recordStore%, l_byteArrayOutputStream%
    Local l_outputStream%, l_savedGameBytes%, jt_0%, l_e%, jsave_N75197%, jt_1%
    l_abeClientInformation = p_abeClientInformation
    l_gameInfo = p_gameInfo
    l_name = p_name
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        jm_putF_3__hSOS(HighScoreNamePersistanceSingleton__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_d352e8ff2d7b9764)), l_name)), this, jgetf_SAVE(HighScoreNamePersistanceSingleton__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_recordStore = RecordStore__s_openRecordStore_2__hOZ(jm_getRecordId_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation), 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_byteArrayOutputStream = ByteArrayOutputStream__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_outputStream = DataOutputStream__new_1(l_byteArrayOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_writeUTF_1__hS(l_outputStream, l_name)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_savedGameBytes = jm_toByteArray_0(l_byteArrayOutputStream)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addRecord_3__hAII(l_recordStore, l_savedGameBytes, 0, jr_alen(l_savedGameBytes))
        If (jexc <> 0) Then
            Exit
        EndIf
        HighScoreNamePersistanceSingleton__uset_name(this, l_name)
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(HighScoreNamePersistanceSingleton__uget_logUtil(this), jgetf_EXCEPTION(HighScoreNamePersistanceSingleton__uget_commonStrings(this)), this, jgetf_SAVE(HighScoreNamePersistanceSingleton__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    jsave_N75197 = jexc
    jexc = 0
    Repeat
        If (l_recordStore <> 0) Then
            PreLogUtil__s_put_3__hSOS(jr_str(jls_2f956cbbdb85d549), this, jgetf_SAVE(HighScoreNamePersistanceSingleton__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_closeRecordStore_0(l_recordStore)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_RecordStoreException))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(HighScoreNamePersistanceSingleton__uget_logUtil(this), jgetf_EXCEPTION(HighScoreNamePersistanceSingleton__uget_commonStrings(this)), this, jgetf_SAVE(HighScoreNamePersistanceSingleton__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N75197
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
; jstr jls_2f956cbbdb85d549 "Closing RecordStore"
; jstr jls_3d0f6b1287188007 "_SN"
; jstr jls_abdba8b3292c7f9a "Loading id: "
; jstr jls_c81301ad8d9c1398 "Deleting: "
; jstr jls_d352e8ff2d7b9764 "Saving: "

