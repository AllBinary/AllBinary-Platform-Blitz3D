; jpackage org.allbinary.game.input
; jclass InputPersistance extends BasicPersitance
; jfield InputPersistance hashtableUtil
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
    Local l_abeClientInformation%, l_recordStore%, l_recordEnum%, l_hashtable%, l_stringBuffer%
    Local l_smallIntegerSingletonFactory%, l_id%
    l_abeClientInformation = p_abeClientInformation
    l_recordStore = RecordStore__s_openRecordStore_2__hUZ(jm_getRecordId_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_recordEnum = jm_enumerateRecords_3__hUUZ(l_recordStore, NullRecordFilter__sget_NULL_RECORD_FILTER(), NullRecordComparator__sget_NULL_RECORD_COMPARATOR(), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_hashtable = 0
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_smallIntegerSingletonFactory = SmallIntegerSingletonFactory__s_getInstance_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_id = 0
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
        l_hashtable = jm_createHashtable_0(StdUtil__s_getInstance_0())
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
    Wend
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_closeRecordStore_0(l_recordStore)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function InputPersistance__m_save_2__pOO%(this%, p_abeClientInformation%, p_hashtable%)
    Local l_abeClientInformation%, l_hashtable%, l_recordStore%, l_gameActionInput%, l_list%
    Local l_input%, l_inputObjectArray%, l_size%, l_index%, jfirst_N71338%, l_index2%, jfirst_N71463%
    l_abeClientInformation = p_abeClientInformation
    l_hashtable = p_hashtable
    PreLogUtil__s_put_3__hSOS(jm_toString_0(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_NOT_SAVING(InputPersistance__uget_persistanceStrings(this))), jm_toString_1__hO__xABHashtable(StringUtil__s_getInstance_0(), l_hashtable))), this, jgetf_SAVE(InputPersistance__uget_commonStrings(this)))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_recordStore = RecordStore__s_openRecordStore_2__hUZ(jm_getRecordId_1__hO__xAbeClientInformationInterface(this, l_abeClientInformation), 1)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_gameActionInput = 0
    l_list = 0
    l_input = 0
    l_inputObjectArray = jm_getKeysAsArray_1__hO__xABHashtable(InputPersistance__uget_hashtableUtil(this), l_hashtable)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jr_alen(l_inputObjectArray)
    l_index = 0
    jfirst_N71338 = 1
    Repeat
        If (Not jfirst_N71338) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N71338 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_gameActionInput = jr_aget(l_inputObjectArray, l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_list = jm_get_1__hO(l_hashtable, jr_aget(l_inputObjectArray, l_index))
        If (jexc <> 0) Then
            Exit
        EndIf
        l_index2 = 0
        jfirst_N71463 = 1
        Repeat
            If (Not jfirst_N71463) Then
                l_index2 = (l_index2 + 1)
            EndIf
            jfirst_N71463 = 0
            If (Not (l_index2 < jm_size_0(l_list))) Then
                Exit
            EndIf
            l_input = jm_get_1__hI(l_list, l_index2)
            If (jexc <> 0) Then
                Exit
            EndIf
        Forever
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_closeRecordStore_0(l_recordStore)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function

