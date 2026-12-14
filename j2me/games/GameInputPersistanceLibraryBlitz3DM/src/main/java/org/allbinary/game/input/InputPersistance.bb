; jpackage org.allbinary.game.input
; jclass InputPersistance extends BasicPersitance
; jfield InputPersistance tsUtil hashtableUtil
Global InputPersistance__sinit% = 0
Function InputPersistance__clinit%()
    If (InputPersistance__sinit <> 0) Then
        Return 0
    EndIf
    InputPersistance__sinit = 1
    BasicPersitance__clinit()
    Return 0
    Return 0
End Function
Function InputPersistance__initFields%(this%)
    InputPersistance__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputPersistance__uset_hashtableUtil(this, HashtableUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputPersistance__init_1%(this%, p_name%)
    Local l_name%
    l_name = p_name
    BasicPersitance__init_1(this, l_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    InputPersistance__initFields(this)
    Return 0
    Return 0
End Function
Function InputPersistance__new_1%(p_name%)
    Local this%
    InputPersistance__clinit()
    this = jnew(jcid_InputPersistance, jsize_InputPersistance)
    InputPersistance__init_1(this, p_name)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function InputPersistance__m_loadAll_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%, l_recordStore%, l_recordEnum%, l_gameActionInputId%, l_inputId%
    Local l_gameActionInput%, l_input%, l_hashtable%, l_gameKeyFactory%, l_stringBuffer%, l_inputFactory%
    Local l_smallIntegerSingletonFactory%, l_stdUtil%, l_recordAsBytes%, l_byteArrayInputStream%
    Local l_inputStream%, l_id%, l_value%, l_gameActionInputIdAsString%, jt_0%, l_e%, jsave_N72892%
    l_abeClientInformation = p_abeClientInformation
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
        l_gameActionInputId = 0
        l_inputId = 0
        l_gameActionInput = 0
        l_input = 0
        l_hashtable = 0
        l_gameKeyFactory = GameKeyMappingFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputFactory = InputFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_stdUtil = StdUtil__s_getInstance_0()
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
            jm_putF_3__hSOS(InputPersistance__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(l_stringBuffer, jgetf_LOADING_ID(InputPersistance__uget_persistanceStrings(this))), l_id)), this, jgetf_LOAD_ALL(InputPersistance__uget_persistanceStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_recordAsBytes = jm_getRecord_2__hOI__xRecordStore_int(InputPersistance__uget_tsUtil(this), l_recordStore, l_id)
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
                l_hashtable = jm_createHashtable_0(l_stdUtil)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_value = 0
                While (jm_available_0(l_inputStream) > 0)
                    l_gameActionInputIdAsString = jm_readUTF_0(l_inputStream)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_value = Integer__s_parseInt_1__hS(l_gameActionInputIdAsString)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_gameActionInputId = l_value
                    jm_readUTF_0(l_inputStream)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_value = Integer__s_parseInt_1__hS(jm_readUTF_0(l_inputStream))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_inputId = l_value
                    l_gameActionInput = jm_getGameKey_1__hI(l_gameKeyFactory, l_gameActionInputId)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_input = jm_getInstanceById_1__hI(l_inputFactory, l_inputId)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    If ((l_input = jgetf_NO_INPUT(l_inputFactory)) Or (l_gameActionInput = 0)) Then
                        jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (l_input = jgetf_NO_INPUT(l_inputFactory)) Then
                            jm_append_1__hS(l_stringBuffer, jgetf_ERROR_LOADING_ID(InputPersistance__uget_persistanceStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_appendlong_1__hL(l_stringBuffer, l_inputId)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_append_1__hS(l_stringBuffer, jgetf_GAME_ACTION_INPUT(InputPersistance__uget_persistanceStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_appendlong_1__hL(l_stringBuffer, l_gameActionInputId)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            PreLogUtil__s_put_3__hSOS(jm_toString_0(l_stringBuffer), this, jgetf_LOAD_ALL(InputPersistance__uget_persistanceStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                        If (l_gameActionInput = 0) Then
                            jm_delete_2__hII(l_stringBuffer, 0, jm_length_0(l_stringBuffer))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_append_1__hS(l_stringBuffer, jgetf_ERROR_LOADING(InputPersistance__uget_persistanceStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_appendlong_1__hL(l_stringBuffer, l_gameActionInputId)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_append_1__hS(l_stringBuffer, jgetf_ID(InputPersistance__uget_persistanceStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            jm_appendlong_1__hL(l_stringBuffer, l_inputId)
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                            PreLogUtil__s_put_3__hSOS(jm_toString_0(l_stringBuffer), this, jgetf_LOAD_ALL(InputPersistance__uget_persistanceStrings(this)))
                            If (jexc <> 0) Then
                                Exit
                            EndIf
                        EndIf
                    Else
                    EndIf
                    jm_put_2__hOO__xInput_Input(l_hashtable, l_input, l_gameActionInput)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                Wend
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hO__xABHashtable(InputPersistance__uget_valueList(this), l_hashtable)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_add_1__hU(InputPersistance__uget_idList(this), jm_getAt_1__hI(l_smallIntegerSingletonFactory, l_id))
                If (jexc <> 0) Then
                    Exit
                EndIf
            Else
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
    jsave_N72892 = jexc
    jexc = 0
    If (l_recordStore <> 0) Then
        PreLogUtil__s_put_3__hSOS(jgetf_CLOSING_RECORDSTORE(InputPersistance__uget_persistanceStrings(this)), this, jgetf_LOAD_ALL(InputPersistance__uget_persistanceStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_closeRecordStore_0(l_recordStore)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N72892
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputPersistance__m_save_2__pOO%(this%, p_abeClientInformation%, p_hashtable%)
    Local l_abeClientInformation%, l_hashtable%, l_recordStore%, l_stringBuffer%, l_byteArrayOutputStream%
    Local l_outputStream%, l_gameActionInput%, l_list%, l_input%, l_savedGameBytes%, l_commonSeps%
    Local l_smallIntegerSingletonFactory%, l_inputObjectArray%, l_size%, l_index%, jfirst_N76198%
    Local l_index2%, jfirst_N76335%, l_gameActionInputIdAsString%, l_inputIdAsString%, jt_0%
    Local l_e%, jsave_N75410%
    l_abeClientInformation = p_abeClientInformation
    l_hashtable = p_hashtable
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        l_stringBuffer = StringMaker__new_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(l_stringBuffer, jgetf_SAVING(InputPersistance__uget_persistanceStrings(this))), jm_toString_1__hO__xABHashtable(StringUtil__s_getInstance_0(), l_hashtable))), this, jgetf_SAVE(InputPersistance__uget_commonStrings(this)))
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
        l_gameActionInput = 0
        l_list = 0
        l_input = 0
        l_savedGameBytes = 0
        l_commonSeps = CommonSeps__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
        If (jexc <> 0) Then
            Exit
        EndIf
        l_inputObjectArray = jm_getKeysAsArray_1__hO__xABHashtable(InputPersistance__uget_hashtableUtil(this), l_hashtable)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_size = jr_alen(l_inputObjectArray)
        l_index = 0
        jfirst_N76198 = 1
        Repeat
            If (Not jfirst_N76198) Then
                l_index = (l_index + 1)
            EndIf
            jfirst_N76198 = 0
            If (Not (l_index < l_size)) Then
                Exit
            EndIf
            l_gameActionInput = jr_aget(l_inputObjectArray, l_index)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_list = jm_get_1__hO__xAny(l_hashtable, jr_aget(l_inputObjectArray, l_index))
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index2 = 0
            jfirst_N76335 = 1
            Repeat
                If (Not jfirst_N76335) Then
                    l_index2 = (l_index2 + 1)
                EndIf
                jfirst_N76335 = 0
                If (Not (l_index2 < jm_size_0(l_list))) Then
                    Exit
                EndIf
                l_gameActionInputIdAsString = jm_toString_0(jm_getAt_1__hI(l_smallIntegerSingletonFactory, jm_getId_0(l_gameActionInput)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_writeUTF_1__hS(l_outputStream, l_gameActionInputIdAsString)
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_writeUTF_1__hS(l_outputStream, jgetf_EQUALS(l_commonSeps))
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_input = jr_aget(jgetf_objectArray(l_list), l_index2)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_inputIdAsString = jm_toString_0(jm_getAt_1__hI(l_smallIntegerSingletonFactory, jm_getId_0(l_input)))
                If (jexc <> 0) Then
                    Exit
                EndIf
                jm_writeUTF_1__hS(l_outputStream, l_inputIdAsString)
                If (jexc <> 0) Then
                    Exit
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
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
    jsave_N75410 = jexc
    jexc = 0
    If (l_recordStore <> 0) Then
        PreLogUtil__s_put_3__hSOS(jgetf_CLOSING_RECORDSTORE(InputPersistance__uget_persistanceStrings(this)), this, jgetf_SAVE(InputPersistance__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_closeRecordStore_0(l_recordStore)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N75410
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

