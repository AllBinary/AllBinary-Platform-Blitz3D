; jpackage org.allbinary.game.configuration.persistance
; jclass KeyValuePersistance extends BasicPersitance
; jfield KeyValuePersistance tsUtil
Global KeyValuePersistance__sinit% = 0
Function KeyValuePersistance__clinit%()
    If (KeyValuePersistance__sinit <> 0) Then
        Return 0
    EndIf
    KeyValuePersistance__sinit = 1
    BasicPersitance__clinit()
    Return 0
    Return 0
End Function
Function KeyValuePersistance__initFields%(this%)
    KeyValuePersistance__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValuePersistance__init_1%(this%, p_recordId%)
    Local l_recordId%
    l_recordId = p_recordId
    BasicPersitance__init_1(this, l_recordId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    KeyValuePersistance__initFields(this)
    Return 0
    Return 0
End Function
Function KeyValuePersistance__new_1%(p_recordId%)
    Local this%
    KeyValuePersistance__clinit()
    this = jnew(jcid_KeyValuePersistance, jsize_KeyValuePersistance)
    KeyValuePersistance__init_1(this, p_recordId)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function KeyValuePersistance__m_loadAll_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    jm_loadAllSize_2__hOI__xAbeClientInformationInterface_int(this, l_abeClientInformation, 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValuePersistance__m_loadAllSize_2__pOI%(this%, p_abeClientInformation%, p_size%)
    Local l_abeClientInformation%, l_size%, l_recordStore%, l_recordEnum%, l_hashtable%, l_name%
    Local l_value%, l_smallIntegerSingletonFactory%, l_stringBuffer%, l_recordAsBytes%, l_byteArrayInputStream%
    Local l_inputStream%, l_id%, l_index%, jfirst_N72872%, jt_0%, l_e%, jsave_N71900%
    l_abeClientInformation = p_abeClientInformation
    l_size = p_size
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        l_recordStore = RecordStore__s_openRecordStore_2__hUZ(jm_getRecordId_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation), 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_recordEnum = jm_enumerateRecords_3__hUUZ(l_recordStore, NullRecordFilter__sget_NULL_RECORD_FILTER(), NullRecordComparator__sget_NULL_RECORD_COMPARATOR(), 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_hashtable = 0
        l_name = 0
        l_value = 0
        l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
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
            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_putF_3__hSOS(KeyValuePersistance__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(l_stringBuffer, jgetf_LOADING_ID(KeyValuePersistance__uget_persistanceStrings(this))), l_id)), this, jgetf_LOAD_ALL(KeyValuePersistance__uget_persistanceStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_recordAsBytes = jm_getRecord_2__hOI__xRecordStore_int(KeyValuePersistance__uget_tsUtil(this), l_recordStore, l_id)
            If (jexc <> 0) Then
                Exit
            EndIf
            If (l_recordAsBytes <> 0) Then
                l_byteArrayInputStream = ByteArrayInputStream__new_1(l_recordAsBytes)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_inputStream = DataInputStream__new_1(l_byteArrayInputStream)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_hashtable = ABHashtable__new_0()
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_index = 0
                jfirst_N72872 = 1
                Repeat
                    If (Not jfirst_N72872) Then
                        l_index = (l_index + 1)
                    EndIf
                    jfirst_N72872 = 0
                    If (Not (l_index < l_size)) Then
                        Exit
                    EndIf
                    l_name = jm_readUTF_0(l_inputStream)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_readUTF_0(l_inputStream)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_value = jm_readUTF_0(l_inputStream)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_put_2__hSS(l_hashtable, l_name, l_value)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Forever
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hO__xABHashtable(KeyValuePersistance__uget_valueList(this), l_hashtable)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hU(KeyValuePersistance__uget_idList(this), jm_getAt_1__hI(l_smallIntegerSingletonFactory, l_id))
                If (jexc <> 0) Then
                    Exit
                EndIf
            EndIf
        Wend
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
    jsave_N71900 = jexc
    jexc = 0
    If (l_recordStore <> 0) Then
        PreLogUtil__s_put_3__hSOS(jgetf_CLOSING_RECORDSTORE(KeyValuePersistance__uget_persistanceStrings(this)), this, jgetf_LOAD_ALL(KeyValuePersistance__uget_persistanceStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_closeRecordStore_0(l_recordStore)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N71900
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValuePersistance__m_save_2__pOO%(this%, p_abeClientInformation%, p_hashtable%)
    Local l_abeClientInformation%, l_hashtable%, l_recordStore%, l_byteArrayOutputStream%, l_outputStream%
    Local l_value%, l_commonSeps%, l_objectArray%, l_anyType%, l_size%, l_index%, jfirst_N74004%
    Local l_tsUtil%, l_savedGameBytes%, jt_0%, l_e%, jsave_N73345%
    l_abeClientInformation = p_abeClientInformation
    l_hashtable = p_hashtable
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        jm_putF_3__hSOS(KeyValuePersistance__uget_logUtil(this), jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_SAVING(KeyValuePersistance__uget_persistanceStrings(this))), jm_toString_1__hO__xABHashtable(StringUtil__s_getInstance_0(), l_hashtable))), this, jgetf_SAVE(KeyValuePersistance__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_recordStore = RecordStore__s_openRecordStore_2__hUZ(jm_getRecordId_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation), 1)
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
        l_value = 0
        l_commonSeps = CommonSeps__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_objectArray = jm_getKeysAsArray_1__hO__xABHashtable(HashtableUtil__s_getInstance_0(), l_hashtable)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_anyType = 0
        l_size = jr_alen(l_objectArray)
        l_index = 0
        jfirst_N74004 = 1
        Repeat
            If (Not jfirst_N74004) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N74004 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            jm_writeUTF_1__hO__xString(l_outputStream, jr_aget(l_objectArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_writeUTF_1__hS(l_outputStream, jgetf_EQUALS(l_commonSeps))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_anyType = jr_aget(l_objectArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_value = jm_get_1__hO__xAny(l_hashtable, l_anyType)
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_writeUTF_1__hS(l_outputStream, l_value)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
        l_tsUtil = TsUtil__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_savedGameBytes = jm_getByteArray_1__hS(l_tsUtil, jm_toString_0(l_byteArrayOutputStream))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_addRecord_3__hAII(l_recordStore, l_savedGameBytes, 0, jr_alen(l_savedGameBytes))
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
    jsave_N73345 = jexc
    jexc = 0
    If (l_recordStore <> 0) Then
        PreLogUtil__s_put_3__hSOS(jgetf_CLOSING_RECORDSTORE(KeyValuePersistance__uget_persistanceStrings(this)), this, jgetf_SAVE(KeyValuePersistance__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_closeRecordStore_0(l_recordStore)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N73345
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function KeyValuePersistance__m_get_1__pI%(this%, p_index%)
    Local l_index%, l_hashtable%
    l_index = p_index
    l_hashtable = jr_aget(jgetf_objectArray(KeyValuePersistance__uget_valueList(this)), l_index)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return l_hashtable
    Return 0
    Return 0
End Function

