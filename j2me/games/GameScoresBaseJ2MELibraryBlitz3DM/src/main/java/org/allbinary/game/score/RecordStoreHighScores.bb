; jpackage org.allbinary.game.score
; jclass RecordStoreHighScores extends HighScores
; jfield RecordStoreHighScores logUtil commonStrings platformRecordIdUtil tsUtil RECORD_ID MAXHIGHSCORES gameInfo abeClientInformation recordComparatorInterface
Global RecordStoreHighScores__sinit% = 0
Global RecordStoreHighScores__sv_hashTable% = 0
Function RecordStoreHighScores__sget_hashTable%()
    RecordStoreHighScores__clinit()
    Return RecordStoreHighScores__sv_hashTable
    Return 0
End Function
Function RecordStoreHighScores__sset_hashTable%(v%)
    RecordStoreHighScores__clinit()
    RecordStoreHighScores__sv_hashTable = v
    Return v
    Return 0
End Function
Function RecordStoreHighScores__clinit%()
    If (RecordStoreHighScores__sinit <> 0) Then
        Return 0
    EndIf
    RecordStoreHighScores__sinit = 1
    HighScores__clinit()
    RecordStoreHighScores__sv_hashTable = jm_createHashtable_0(StdUtil__s_getInstance_0())
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__initFields%(this%)
    RecordStoreHighScores__uset_logUtil(this, LogUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RecordStoreHighScores__uset_commonStrings(this, CommonStrings__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RecordStoreHighScores__uset_platformRecordIdUtil(this, PlatformRecordIdUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RecordStoreHighScores__uset_tsUtil(this, TsUtil__s_getInstance_0())
    If (jexc <> 0) Then
        Return 0
    EndIf
    RecordStoreHighScores__uset_RECORD_ID(this, jr_str(jls_3fc46567c8cdd6ec))
    If (jexc <> 0) Then
        Return 0
    EndIf
    RecordStoreHighScores__uset_MAXHIGHSCORES(this, 100)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__init_6%(this%, p_abeClientInformation%, p_gameInfo%, p_name%, p_heading%, p_columnTwoHeading%, p_recordComparatorInterface%)
    Local l_abeClientInformation%, l_gameInfo%, l_name%, l_heading%, l_columnTwoHeading%, l_recordComparatorInterface%
    l_abeClientInformation = p_abeClientInformation
    l_gameInfo = p_gameInfo
    l_name = p_name
    l_heading = p_heading
    l_columnTwoHeading = p_columnTwoHeading
    l_recordComparatorInterface = p_recordComparatorInterface
    HighScores__init_3(this, l_name, l_heading, l_columnTwoHeading)
    If (jexc <> 0) Then
        Return 0
    EndIf
    RecordStoreHighScores__initFields(this)
    RecordStoreHighScores__uset_abeClientInformation(this, l_abeClientInformation)
    RecordStoreHighScores__uset_gameInfo(this, l_gameInfo)
    RecordStoreHighScores__uset_recordComparatorInterface(this, l_recordComparatorInterface)
    jm_load_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__new_6%(p_abeClientInformation%, p_gameInfo%, p_name%, p_heading%, p_columnTwoHeading%, p_recordComparatorInterface%)
    Local this%
    RecordStoreHighScores__clinit()
    this = jnew(jcid_RecordStoreHighScores, jsize_RecordStoreHighScores)
    RecordStoreHighScores__init_6(this, p_abeClientInformation, p_gameInfo, p_name, p_heading, p_columnTwoHeading, p_recordComparatorInterface)
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return this
    Return 0
End Function
Function RecordStoreHighScores__s_getInstance_6__pOOSSSO%(p_abeClientInformation%, p_gameInfo%, p_highScoreName%, p_heading%, p_columnTwoHeading%, p_recordComparatorInterface%)
    Local l_abeClientInformation%, l_gameInfo%, l_highScoreName%, l_heading%, l_columnTwoHeading%
    Local l_recordComparatorInterface%, l_highScoresCanBeNull%, l_highScores%
    RecordStoreHighScores__clinit()
    l_abeClientInformation = p_abeClientInformation
    l_gameInfo = p_gameInfo
    l_highScoreName = p_highScoreName
    l_heading = p_heading
    l_columnTwoHeading = p_columnTwoHeading
    l_recordComparatorInterface = p_recordComparatorInterface
    l_highScoresCanBeNull = jm_get_1__hO__xAny(RecordStoreHighScores__sget_hashTable(), l_highScoreName)
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (l_highScoresCanBeNull = 0) Then
        l_highScores = RecordStoreHighScores__new_6(l_abeClientInformation, l_gameInfo, l_highScoreName, l_heading, l_columnTwoHeading, l_recordComparatorInterface)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jm_put_2__hSO__xString_HighScores(RecordStoreHighScores__sget_hashTable(), jm_getName_0(l_highScores), l_highScores)
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return l_highScores
    EndIf
    Return l_highScoresCanBeNull
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__m_getRecordId_1__pO%(this%, p_abeClientInformation%)
    Local l_abeClientInformation%
    l_abeClientInformation = p_abeClientInformation
    Return jm_getRecordId_2__hOS__xAbeClientInformationInterface_String(RecordStoreHighScores__uget_platformRecordIdUtil(this), l_abeClientInformation, jm_toString_0(jm_append_1__hS(jm_append_1__hS(jm_append_1__hS(StringMaker__new_0(), jgetf_UNDERSCORE(CommonSeps__s_getInstance_0())), jm_getName_0(this)), RecordStoreHighScores__uget_RECORD_ID(this))))
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__m_addHighScore_1__pO%(this%, p_newHighScore%)
    Local l_newHighScore%, l_recordStore%, l_highScoreBytes%, l_recordId%, jt_0%, l_e%, jt_1%
    Local jt_2%, jsave_N74249%, jt_3%
    l_newHighScore = p_newHighScore
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        jm_putF_3__hSOS(RecordStoreHighScores__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_69fd09713f7a1e15)), jm_getScore_0(l_newHighScore))), this, jgetf_ADD(RecordStoreHighScores__uget_commonStrings(this)))
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_isTooManyHighScores_0(this) <> 0) Then
            jm_putF_3__hSOS(RecordStoreHighScores__uget_logUtil(this), jr_str(jls_a3293dc621ad6f38), this, jgetf_ADD(RecordStoreHighScores__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_removeLowestHighScore_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        l_recordStore = RecordStore__s_openRecordStore_2__hOZ(jm_getRecordId_1__hO(this, RecordStoreHighScores__uget_abeClientInformation(this)), 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_highScoreBytes = jm_getAsBytes_0(l_newHighScore)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_recordId = jm_addRecord_3__hAII(l_recordStore, l_highScoreBytes, 0, jr_alen(l_highScoreBytes))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_load_0(this)
        If (jexc <> 0) Then
            Exit
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_RecordStoreException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_EXCEPTION(RecordStoreHighScores__uget_commonStrings(this)), this, jgetf_ADD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_IOException))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_EXCEPTION(RecordStoreHighScores__uget_commonStrings(this)), this, jgetf_ADD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jt_2 = (jexc <> 0)
            If jt_2 Then
                jt_2 = (jr_catch(jcid_Exception))
            EndIf
            If jt_2 Then
                l_e = jexc
                jexc = 0
                jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_EXCEPTION(RecordStoreHighScores__uget_commonStrings(this)), this, jgetf_ADD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            EndIf
        EndIf
    EndIf
    jsave_N74249 = jexc
    jexc = 0
    Repeat
        If (l_recordStore <> 0) Then
            PreLogUtil__s_put_3__hSOS(jr_str(jls_2f956cbbdb85d549), this, jgetf_ADD(RecordStoreHighScores__uget_commonStrings(this)))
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
    jt_3 = (jexc <> 0)
    If jt_3 Then
        jt_3 = (jr_catch(jcid_RecordStoreException))
    EndIf
    If jt_3 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_EXCEPTION(RecordStoreHighScores__uget_commonStrings(this)), this, jgetf_ADD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N74249
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__m_removeLowestHighScore_0%(this%)
    Local l_recordStore%, l_recordEnum%, l_scoreComparator%, l_bestHighScore%, l_recordAsBytes%
    Local l_byteArrayInputStream%, l_inputStream%, l_id%, l_name%, l_nextScore%, l_nextCurrentHighScore%
    Local jt_0%, l_e%, jt_1%, jsave_N75331%, jt_2%
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        l_recordStore = RecordStore__s_openRecordStore_2__hOZ(jm_getRecordId_1__hO(this, RecordStoreHighScores__uget_abeClientInformation(this)), 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_recordEnum = jm_enumerateRecords_3__hUUZ(l_recordStore, NullRecordFilter__sget_NULL_RECORD_FILTER(), NullRecordComparator__sget_NULL_RECORD_COMPARATOR(), 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        l_scoreComparator = (RecordStoreHighScores__uget_recordComparatorInterface(this))
        l_bestHighScore = HighScore__new_4(($FFFFFFFF), jr_str(jls_334c4a4c42fdb79d), GameInfo__sget_NONE(), jm_getBestScore_0(l_scoreComparator))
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
            l_recordAsBytes = jm_getRecord_2__hOI__xRecordStore_int(RecordStoreHighScores__uget_tsUtil(this), l_recordStore, l_id)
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
                l_name = jm_readUTF_0(l_inputStream)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_nextScore = jm_readLong_0(l_inputStream)
                If (jexc <> 0) Then
                    Exit
                EndIf
                l_nextCurrentHighScore = HighScore__new_4(l_id, l_name, GameInfo__sget_NONE(), l_nextScore)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compare_2__hUU(RecordStoreHighScores__uget_recordComparatorInterface(this), jm_getAsBytes_0(l_nextCurrentHighScore), jm_getAsBytes_0(l_bestHighScore)) = RecordComparator__sget_FOLLOWS()) Then
                    l_bestHighScore = l_nextCurrentHighScore
                EndIf
            EndIf
        Wend
        If (jexc <> 0) Then
            Exit
        EndIf
        If (jm_getId_0(l_bestHighScore) <> ($FFFFFFFF)) Then
            jm_putF_3__hSOS(RecordStoreHighScores__uget_logUtil(this), jm_toString_0(jm_appendlong_1__hL(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_f4e06406543b398b)), jm_getScore_0(l_bestHighScore))), this, jgetf_LOAD(RecordStoreHighScores__uget_commonStrings(this)))
            If (jexc <> 0) Then
                Exit
            EndIf
            jm_deleteRecord_1__hI(l_recordStore, jm_getId_0(l_bestHighScore))
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_RecordStoreException))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_EXCEPTION(RecordStoreHighScores__uget_commonStrings(this)), this, jr_str(jls_d2bfc91da84fcafe), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_1 = (jexc <> 0)
        If jt_1 Then
            jt_1 = (jr_catch(jcid_Exception))
        EndIf
        If jt_1 Then
            l_e = jexc
            jexc = 0
            jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_EXCEPTION(RecordStoreHighScores__uget_commonStrings(this)), this, jr_str(jls_d2bfc91da84fcafe), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        EndIf
    EndIf
    jsave_N75331 = jexc
    jexc = 0
    Repeat
        If (l_recordStore <> 0) Then
            PreLogUtil__s_put_3__hSOS(jr_str(jls_2f956cbbdb85d549), this, jr_str(jls_d2bfc91da84fcafe))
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
    jt_2 = (jexc <> 0)
    If jt_2 Then
        jt_2 = (jr_catch(jcid_RecordStoreException))
    EndIf
    If jt_2 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_EXCEPTION(RecordStoreHighScores__uget_commonStrings(this)), this, jr_str(jls_d2bfc91da84fcafe), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N75331
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__m_load_0%(this%)
    Local l_recordStore%, l_recordEnum%, l_recordAsBytes%, l_byteArrayInputStream%, l_inputStream%
    Local l_id%, l_name%, l_score%, l_newHighScore%, l_list%, l_size%, l_lastIndex%, l_index%
    Local jfirst_N77925%, l_highScore%, jt_0%, l_e%, jt_1%, jt_2%, jt_3%, jt_4%, jsave_N76894%
    Local jt_5%
    l_recordStore = NullRecordStore__sget_NULL_RECORD_STORE()
    Repeat
        l_recordStore = RecordStore__s_openRecordStore_2__hOZ(jm_getRecordId_1__hO(this, RecordStoreHighScores__uget_abeClientInformation(this)), 1)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_setList_1__hO__xBasicArrayListD(this, BasicArrayListD__new_0())
        If (jexc <> 0) Then
            Exit
        EndIf
        l_recordEnum = jm_enumerateRecords_3__hUUZ(l_recordStore, NullRecordFilter__sget_NULL_RECORD_FILTER(), NullRecordComparator__sget_NULL_RECORD_COMPARATOR(), 1)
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
            l_recordAsBytes = jm_getRecord_2__hOI__xRecordStore_int(RecordStoreHighScores__uget_tsUtil(this), l_recordStore, l_id)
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
                Repeat
                    l_name = jm_readUTF_0(l_inputStream)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_score = jm_readLong_0(l_inputStream)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_newHighScore = HighScore__new_4(l_id, l_name, GameInfo__sget_NONE(), l_score)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_list = jm_getList_0(this)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_size = jm_size_0(l_list)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    l_lastIndex = l_size
                    l_index = 0
                    jfirst_N77925 = 1
                    Repeat
                        If (Not jfirst_N77925) Then
                            l_index = (l_index + 1)
                        EndIf
                        jfirst_N77925 = 0
                        If (Not (l_index < l_size)) Then
                            Exit
                        EndIf
                        l_highScore = jr_aget(jgetf_objectArray(l_list), l_index)
                        If (jexc <> 0) Then
                            Exit
                        EndIf
                        If (jm_compare_2__hUU(RecordStoreHighScores__uget_recordComparatorInterface(this), jm_getAsBytes_0(l_newHighScore), jm_getAsBytes_0(l_highScore)) = RecordComparator__sget_PRECEDES()) Then
                            l_lastIndex = l_index
                            Exit
                        EndIf
                    Forever
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jm_addAt_2__hIO__xint_HighScore(l_list, l_lastIndex, l_newHighScore)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Exit
                Forever
                jt_0 = (jexc <> 0)
                If jt_0 Then
                    jt_0 = (jr_catch(jcid_EOFException))
                EndIf
                If jt_0 Then
                    l_e = jexc
                    jexc = 0
                    jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jr_str(jls_4423718c61c4e8a4), this, jgetf_LOAD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    jthrow(l_e)
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                EndIf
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
    jt_1 = (jexc <> 0)
    If jt_1 Then
        jt_1 = (jr_catch(jcid_RecordStoreNotFoundException))
    EndIf
    If jt_1 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jr_str(jls_ae599fbd01e5649d), this, jgetf_LOAD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    Else
        jt_2 = (jexc <> 0)
        If jt_2 Then
            jt_2 = (jr_catch(jcid_RecordStoreException))
        EndIf
        If jt_2 Then
            l_e = jexc
            jexc = 0
            jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_UNKNOWN(RecordStoreHighScores__uget_commonStrings(this)), this, jgetf_LOAD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
            If (jexc <> 0) Then
                Return 0
            EndIf
        Else
            jt_3 = (jexc <> 0)
            If jt_3 Then
                jt_3 = (jr_catch(jcid_IOException))
            EndIf
            If jt_3 Then
                l_e = jexc
                jexc = 0
                jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_UNKNOWN(RecordStoreHighScores__uget_commonStrings(this)), this, jgetf_LOAD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
                If (jexc <> 0) Then
                    Return 0
                EndIf
            Else
                jt_4 = (jexc <> 0)
                If jt_4 Then
                    jt_4 = (jr_catch(jcid_Exception))
                EndIf
                If jt_4 Then
                    l_e = jexc
                    jexc = 0
                    jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_UNKNOWN(RecordStoreHighScores__uget_commonStrings(this)), this, jgetf_LOAD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
                    If (jexc <> 0) Then
                        Return 0
                    EndIf
                EndIf
            EndIf
        EndIf
    EndIf
    jsave_N76894 = jexc
    jexc = 0
    Repeat
        If (l_recordStore <> 0) Then
            PreLogUtil__s_put_3__hSOS(jr_str(jls_2f956cbbdb85d549), this, jgetf_LOAD(RecordStoreHighScores__uget_commonStrings(this)))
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
    jt_5 = (jexc <> 0)
    If jt_5 Then
        jt_5 = (jr_catch(jcid_RecordStoreException))
    EndIf
    If jt_5 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_EXCEPTION(RecordStoreHighScores__uget_commonStrings(this)), this, jgetf_LOAD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    If (jexc = 0) Then
        jexc = jsave_N76894
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__m_isTooManyHighScores_0%(this%)
    Local jt_0%
    jt_0 = (jm_getList_0(this) <> 0)
    If jt_0 Then
        jt_0 = (jm_size_0(jm_getList_0(this)) < RecordStoreHighScores__uget_MAXHIGHSCORES(this))
    EndIf
    If jt_0 Then
        Return 0
    Else
        jm_putF_3__hSOS(RecordStoreHighScores__uget_logUtil(this), jm_toString_0(jm_appendint_1__hI(jm_append_1__hS(StringMaker__new_0(), jr_str(jls_5efc966ad19c0137)), RecordStoreHighScores__uget_MAXHIGHSCORES(this))), this, jr_str(jls_0f289f87f15b505c))
        If (jexc <> 0) Then
            Return 0
        EndIf
        Return 1
    EndIf
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__m_isBestScore_1__pO%(this%, p_newHighScore%)
    Local l_newHighScore%, l_list%, l_size%, l_index%, jfirst_N79148%, l_highScore%, jt_0%, l_e%
    l_newHighScore = p_newHighScore
    Repeat
        If (jm_isTooManyHighScores_0(this) = 0) Then
            jm_putF_3__hSOS(RecordStoreHighScores__uget_logUtil(this), jr_str(jls_ea945888f46344ce), this, jr_str(jls_e9c0371dd92d8bf6))
            If (jexc <> 0) Then
                Exit
            EndIf
            Return 1
        Else
            l_list = jm_getList_0(this)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_size = jm_size_0(l_list)
            If (jexc <> 0) Then
                Exit
            EndIf
            l_index = 0
            jfirst_N79148 = 1
            Repeat
                If (Not jfirst_N79148) Then
                    l_index = (l_index + 1)
                EndIf
                jfirst_N79148 = 0
                If (Not (l_index < l_size)) Then
                    Exit
                EndIf
                l_highScore = jr_aget(jgetf_objectArray(l_list), l_index)
                If (jexc <> 0) Then
                    Exit
                EndIf
                If (jm_compare_2__hUU(RecordStoreHighScores__uget_recordComparatorInterface(this), jm_getAsBytes_0(l_newHighScore), jm_getAsBytes_0(l_highScore)) = RecordComparator__sget_FOLLOWS()) Then
                    jm_putF_3__hSOS(RecordStoreHighScores__uget_logUtil(this), jr_str(jls_2ba7b1feb4118652), this, jr_str(jls_e9c0371dd92d8bf6))
                    If (jexc <> 0) Then
                        Exit
                    EndIf
                    Return 1
                EndIf
            Forever
            If (jexc <> 0) Then
                Exit
            EndIf
        EndIf
        jm_putF_3__hSOS(RecordStoreHighScores__uget_logUtil(this), jr_str(jls_6b9ff2f216f8854b), this, jr_str(jls_e9c0371dd92d8bf6))
        If (jexc <> 0) Then
            Exit
        EndIf
        Return 0
        Exit
    Forever
    jt_0 = (jexc <> 0)
    If jt_0 Then
        jt_0 = (jr_catch(jcid_Exception))
    EndIf
    If jt_0 Then
        l_e = jexc
        jexc = 0
        jm_put_4__hSOSU(RecordStoreHighScores__uget_logUtil(this), jgetf_EXCEPTION(RecordStoreHighScores__uget_commonStrings(this)), this, jgetf_ADD(RecordStoreHighScores__uget_commonStrings(this)), l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
        jthrow(l_e)
        If (jexc <> 0) Then
            Return 0
        EndIf
    EndIf
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return 0
    Return 0
End Function
Function RecordStoreHighScores__m_toString_0%(this%)
    Local l_stringBuffer%, l_list%, l_size%, l_index%, jfirst_N79899%, l_highScore%
    l_stringBuffer = StringMaker__new_0()
    If (jexc <> 0) Then
        Return 0
    EndIf
    jm_append_1__hS(l_stringBuffer, HighScores__m_toString_0(this))
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_list = jm_getList_0(this)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_size = jm_size_0(l_list)
    If (jexc <> 0) Then
        Return 0
    EndIf
    l_index = 0
    jfirst_N79899 = 1
    Repeat
        If (Not jfirst_N79899) Then
            l_index = (l_index + 1)
        EndIf
        jfirst_N79899 = 0
        If (Not (l_index < l_size)) Then
            Exit
        EndIf
        l_highScore = jr_aget(jgetf_objectArray(l_list), l_index)
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jm_getScoreString_0(l_highScore))
        If (jexc <> 0) Then
            Exit
        EndIf
        jm_append_1__hS(l_stringBuffer, jgetf_COMMA_SEP(CommonSeps__s_getInstance_0()))
        If (jexc <> 0) Then
            Exit
        EndIf
    Forever
    If (jexc <> 0) Then
        Return 0
    EndIf
    Return jm_toString_0(l_stringBuffer)
    Return 0
    Return 0
End Function
; jstr jls_0f289f87f15b505c "isTooManyHighScores"
; jstr jls_2ba7b1feb4118652 "Obtained a High Score"
; jstr jls_2f956cbbdb85d549 "Closing RecordStore"
; jstr jls_334c4a4c42fdb79d "none"
; jstr jls_3fc46567c8cdd6ec "_HS"
; jstr jls_4423718c61c4e8a4 "EOF"
; jstr jls_5efc966ad19c0137 "HighScores RecordStore Max Reached: "
; jstr jls_69fd09713f7a1e15 "Adding HighScore: "
; jstr jls_6b9ff2f216f8854b "Not a High Score"
; jstr jls_a3293dc621ad6f38 "Removing Lowest Score"
; jstr jls_ae599fbd01e5649d "No High Scores"
; jstr jls_d2bfc91da84fcafe "removeLowestHighScore"
; jstr jls_e9c0371dd92d8bf6 "isBestScore"
; jstr jls_ea945888f46344ce "Slot Available for a High Score"
; jstr jls_f4e06406543b398b "Removing Lowest HighScore: "

