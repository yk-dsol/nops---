package jp.co.ntt_f.ops.operation.bizcomponent.equipinfoget.regintmeasdisp.equipstatcompare;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.message.cs.ICsMessage;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.db.DBUtil;
import jp.co.ntt_f.ops.base.util.db.HintClause;
import jp.co.ntt_f.ops.base.util.db.OrderByClause;
import jp.co.ntt_f.ops.base.util.db.SelectClause;
import jp.co.ntt_f.ops.base.util.db.SimpleSQLExecuter;
import jp.co.ntt_f.ops.base.util.db.WhereClause;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.KeihoSibtCdConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.ProcessResultConstants;
import jp.co.ntt_f.ops.common.constants.SnapSbtConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.AlarmSnapInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.AsstManageCOListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipGroupListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareInitInfoGetReqMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.EquipStatCompareInitInfoGetRsltMsgBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.FloorListInfoBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.MeasSnapInfoGetRsltBO;
import jp.co.ntt_f.ops.message.cs.equipinfoget.regintmeasdisp.equipstatcompare.OpeTimeSnapInfoGetRsltBO;
import jp.co.ntt_f.ops.operation.bizcomponent.base.AbstractOperationBusinessComponent;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 画面初期表示制御処理ビジネスコンポーネントです。</p>
 * <p>[詳 細] 画面初期表示制御処理を実行します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/09/14 CWK2-0160 MA 対応。</p>
 * <p>Copyright(c) 2005,2006 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 原口 雅則
 * @author 2006/09/14 野崎 啓史 CWK2-0160 MA 故障対応
 */
final class EquipStatCompareInitInfoGetBC extends AbstractOperationBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipStatCompareInitInfoGetBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名（処理名）：画面初期表示制御処理
     */
    private static final String FUNCTION_NAME = "画面初期表示制御処理";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
    .getMessageHandlingHelper(EquipStatCompareInitInfoGetBC.class);

    /**
     * プログラム名です。
     */
    private static final String PG_NAME = "EquipStatCompareInitInfoGetBC";

    /**
     * ヒント句 (SELECT) です。
     */
    private static final String HINT_SEL = DBUtil.createSelHintComment(PG_NAME);

    /**
     * 設備・号器情報の検索結果が 0 の場合のメッセージＩＤです。
     */
    private static final String MESSAGE_ID_CZ00106 = "CZ00106";

    // CWK2-0160MA 追加開始
    /**
     * 監視装置を表す装置群CDです。
     */
    private static final int SOTIGN_CD_MONITORING_EQUIP = 17;
    // CWK2-0160MA 追加終了

    /**
     * <p>[概 要] コンストラクタです。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param componentContext 共有オブジェクト格納オブジェクト
     */
    public EquipStatCompareInitInfoGetBC(BusinessComponentContext componentContext) {

        super(componentContext);
    }


    /**
     * <p>[概 要] 画面初期表示制御処理を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 画面初期表示制御処理に失敗した場合
     * @throws EscapeBusinessComponentException 画面初期表示制御処理に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
    throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "開始");
        }

        // 初期情報取得要求電文取得
        EquipStatCompareInitInfoGetReqMsgBO request = (EquipStatCompareInitInfoGetReqMsgBO) context
                        .get(ICsMessage.REQUEST_MESSAGE_KEY);

        // 返却パラメータを設定する。
        EquipStatCompareInitInfoGetRsltMsgBO response =
                new EquipStatCompareInitInfoGetRsltMsgBO(request);

        try {

            // ＤＢコネクションの取得
            DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);

            // 号器・装置情報の取得
            List equipInfo = getEquipInfo(conn, request);

            // 警報スナップ情報の取得
            List alarmSnap = getAlarmSnapInfo(conn, request);

            List measSnap = new ArrayList();
            // スナップ種別１が「一時」かつ
            // スナップ種別２が「一時」の場合
            if (request.getSnapSbt1().equals(SnapSbtConstants.TEMP)
              && request.getSnapSbt2().equals(SnapSbtConstants.TEMP)) {

                // 計測スナップ情報の取得
                measSnap = getMeasSnapInfo(conn, request);
            }

            // 運転時間スナップ情報の取得
            List opeTimeSnap = getOpeTimeSnapInfo(conn, request);

            // 処理結果に「正常」を設定する
            response.setProcessResult(ProcessResultConstants.NORMAL);

            // 取得情報を設定する
            // 設備・号器情報件数
            response.setEquipInfoKensu(equipInfo.size());
            // 設備・号器情報
            EquipInfoGetRsltBO[] equipInfoBO =
                    (EquipInfoGetRsltBO[]) equipInfo.toArray(new EquipInfoGetRsltBO[0]);
            response.setEquipInfo(equipInfoBO);
            // 警報スナップ情報件数
            response.setAlarmSnapInfoKensu(alarmSnap.size());
            // 警報スナップ情報
            AlarmSnapInfoGetRsltBO[] alarmSnapInfoBO =
                    (AlarmSnapInfoGetRsltBO[]) alarmSnap.toArray(new AlarmSnapInfoGetRsltBO[0]);
            response.setAlarmSnapInfo(alarmSnapInfoBO);
            // 計測スナップ情報件数
            response.setMeasSnapInfoKensu(measSnap.size());
            // 計測スナップ情報
            MeasSnapInfoGetRsltBO[] measSnapInfoBO =
                    (MeasSnapInfoGetRsltBO[]) measSnap.toArray(new MeasSnapInfoGetRsltBO[0]);
            response.setMeasSnapInfo(measSnapInfoBO);
            // 運転時間スナップ情報件数
            response.setOpeTimeSnapInfoKensu(opeTimeSnap.size());
            // 運転時間スナップ情報
            OpeTimeSnapInfoGetRsltBO[] opeTimeSnapInfoBO =
                    (OpeTimeSnapInfoGetRsltBO[]) opeTimeSnap.toArray(new OpeTimeSnapInfoGetRsltBO[0]);
            response.setOpeTimeSnapInfo(opeTimeSnapInfoBO);

            List equipResult = new ArrayList();
            List floorResult = new ArrayList();
            List asstResult = new ArrayList();
            String equipUniqueKey;
            String floorUniqueKey;
            String asstUniqueKey;
            List equipUniqueKeyList = new ArrayList();
            List floorUniqueKeyList = new ArrayList();
            List asstUniqueKeyList = new ArrayList();

            for (int i = 0; i < equipInfoBO.length; i++) {
                // nullは除外
                // CWK2-0160MA 修正開始
                //if (equipInfoBO[i].getSotignCd() != NullValueConstants.INT_NULL) {
                if (equipInfoBO[i].getSotignCd() != NullValueConstants.INT_NULL
                        && equipInfoBO[i].getSotignCd() != SOTIGN_CD_MONITORING_EQUIP) {
                // CWK2-0160MA 修正終了
                    // UniqueKeyの生成
                    equipUniqueKey = String.valueOf(equipInfoBO[i].getSotignCd());
                    // 同じ装置群CDが含まれていない場合のみ
                    if (!equipUniqueKeyList.contains(equipUniqueKey)) {
                        equipUniqueKeyList.add(equipUniqueKey);
                        EquipGroupListInfoBO rec = new EquipGroupListInfoBO();
                        rec.setSotignCd(equipInfoBO[i].getSotignCd());
                        rec.setSotignNm(equipInfoBO[i].getSotignNm());
                        equipResult.add(rec);
                    }
                }
                if (equipInfoBO[i].getFloorCd() != NullValueConstants.INT_NULL) {
                    // UniqueKeyの生成
                    floorUniqueKey = String.valueOf(equipInfoBO[i].getFloorCd());
                    // 同じ設置フロアCDが含まれていない場合のみ
                    if (!floorUniqueKeyList.contains(floorUniqueKey)) {
                        floorUniqueKeyList.add(floorUniqueKey);
                        FloorListInfoBO rec = new FloorListInfoBO();
                        rec.setFloorCd(equipInfoBO[i].getFloorCd());
                        rec.setFloorNm(equipInfoBO[i].getFloorNm());
                        floorResult.add(rec);
                    }
                }
                if (equipInfoBO[i].getSisnkaiCd() != NullValueConstants.INT_NULL) {
                    // UniqueKeyの生成
                    asstUniqueKey = String.valueOf(equipInfoBO[i].getSisnkaiCd());
                    // 同じ資産管理会社CDが含まれていない場合のみ
                    if (!asstUniqueKeyList.contains(asstUniqueKey)) {
                        asstUniqueKeyList.add(asstUniqueKey);
                        AsstManageCOListInfoBO rec = new AsstManageCOListInfoBO();
                        rec.setSisnkaiCd(equipInfoBO[i].getSisnkaiCd());
                        rec.setSisnkaiNm(equipInfoBO[i].getSisnkaiNm());
                        asstResult.add(rec);
                    }
                }
            }
            // 設備群リスト件数
            response.setEquipGroupListInfoKensu(equipResult.size());
            // 設備群リスト情報
            EquipGroupListInfoBO[] equipGroup =
                    (EquipGroupListInfoBO[]) equipResult.toArray(new EquipGroupListInfoBO[0]);
            Arrays.sort(equipGroup, new Comparator() {
                public int compare(Object left, Object right) {
                    EquipGroupListInfoBO b1 = (EquipGroupListInfoBO) left;
                    EquipGroupListInfoBO b2 = (EquipGroupListInfoBO) right;

                    if (!b1.getSotignNm().equals(b2.getSotignNm())) {
                        return b1.getSotignNm().compareTo(b2.getSotignNm());
                    }
                    return b1.getSotignCd() - b2.getSotignCd();
                }
            });
            response.setEquipGroupListInfo(equipGroup);
            // フロアリスト件数
            response.setFloorListInfoKensu(floorResult.size());
            // フロアリスト情報
            FloorListInfoBO[] floorGroup =
                    (FloorListInfoBO[]) floorResult.toArray(new FloorListInfoBO[0]);
            Arrays.sort(floorGroup, new Comparator() {
                public int compare(Object left, Object right) {
                    FloorListInfoBO b1 = (FloorListInfoBO) left;
                    FloorListInfoBO b2 = (FloorListInfoBO) right;

                    return b1.getFloorCd() - b2.getFloorCd();
                }
            });
            response.setFloorListInfo(floorGroup);
            // 資産管理会社リスト件数
            response.setAsstManageCOListInfoKensu(asstResult.size());
            // 資産管理会社リスト情報
            AsstManageCOListInfoBO[] asstList =
                    (AsstManageCOListInfoBO[]) asstResult.toArray(new AsstManageCOListInfoBO[0]);
            Arrays.sort(asstList, new Comparator() {
                public int compare(Object left, Object right) {
                    AsstManageCOListInfoBO b1 = (AsstManageCOListInfoBO) left;
                    AsstManageCOListInfoBO b2 = (AsstManageCOListInfoBO) right;

                    if (!b1.getSisnkaiNm().equals(b2.getSisnkaiNm())) {
                        return b1.getSisnkaiNm().compareTo(b2.getSisnkaiNm());
                    }
                    return b1.getSisnkaiCd() - b2.getSisnkaiCd();
                }
            });
            response.setAsstManageCOListInfo(asstList);

            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, response);

        } catch (SQLException e) {
            // データベース異常
            throw new BusinessComponentException(e.getMessage(), e);

        } catch (EscapeBusinessComponentException e) {

            // 警告情報を結果電文へ格納
            response.setDialogMessageId(MESSAGE_ID_CZ00106);
            response.setDialogMessage(MessageHandlerUtil
                            .getMessage(MESSAGE_ID_CZ00106));
            response.setProcessResult(ProcessResultConstants.ERROR);
            // 結果電文をコンポーネントコンテキストに格納
            context.put(ICsMessage.RESPONSE_MESSAGE_KEY, response);

            throw e;
        }

        if (MHH.isDebug()) {
            MHH.debug(FUNCTION_NAME + "終了");
        }
    }


    /**
     * <p>[概 要] 設備・号器情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 初期情報取得要求電文
     * @return 更新件数
     * @throws SQLException 設備・号器情報の取得に失敗した場合
     * @throws EscapeBusinessComponentException 設備・号器情報の取得に失敗した場合
     */
    private List getEquipInfo(
            DBConnection conn,
            EquipStatCompareInitInfoGetReqMsgBO request)
    throws SQLException, EscapeBusinessComponentException {

        List ret = null;

        // 設備・号器情報取得条件格納クラス
        EquipInfoGetReqBO reqBO = new EquipInfoGetReqBO();

        reqBO.setBillId(request.getBillId());
        reqBO.setKirokuMdt1(toTimestamp(request.getKirokuMdt1()));
        reqBO.setKirokuMdt2(toTimestamp(request.getKirokuMdt2()));

        EquipInfoGetDAO getDAO =
                    new EquipInfoGetDAO(request.getUserId());

        ret = (List) getDAO.select(conn, reqBO);

        // 該当データなし
        if (ret.isEmpty()) {

            throw new EscapeBusinessComponentException();
        }

        return ret;
    }


    /**
     * <p>[概 要] 警報スナップ情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 初期情報取得要求電文
     * @return 警報スナップ情報
     * @throws SQLException 警報スナップ情報の取得に失敗した場合
     */
    private List getAlarmSnapInfo(
            DBConnection conn,
            EquipStatCompareInitInfoGetReqMsgBO request)
    throws SQLException {

        List ret = null;
        List result = new ArrayList();

        // スナップ情報取得条件格納クラス
        SnapInfoGetReqBO reqBO = new SnapInfoGetReqBO();

        reqBO.setSnapGid1(request.getSnapGid1());
        reqBO.setSnapGid2(request.getSnapGid2());
        reqBO.setKirokuMdt1(toTimestamp(request.getKirokuMdt1()));
        reqBO.setKirokuMdt2(toTimestamp(request.getKirokuMdt2()));

        AlarmSnapInfoGetDAO getDAO =
                    new AlarmSnapInfoGetDAO(request.getUserId());

        ret = (List) getDAO.select(conn, reqBO);

        String motSetteiNm = getSetteiNm(conn, reqBO.getKirokuMdt1());
        String sakSetteiNm = getSetteiNm(conn, reqBO.getKirokuMdt2());

        for (int i = 0; i < ret.size(); i++) {

            AlarmSnapInfoGetRsltBO rslt = (AlarmSnapInfoGetRsltBO) ret.get(i);

            if (rslt.getMotKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                rslt.setMotSetteisbt1Nm(motSetteiNm);
            }
            if (rslt.getSakKeihoSibtCd() == KeihoSibtCdConstants.MEAS_THRESHOLD) {
                rslt.setSakSetteisbt1Nm(sakSetteiNm);
            }

            result.add(rslt);
        }

        return result;
    }


    /**
     * <p>[概 要] 計測スナップ情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 初期情報取得要求電文
     * @return 計測スナップ情報
     * @throws SQLException 計測スナップ情報の取得に失敗した場合
     */
    private List getMeasSnapInfo(
            DBConnection conn,
            EquipStatCompareInitInfoGetReqMsgBO request)
    throws SQLException {

        List ret = null;
        List result = new ArrayList();

        // スナップ情報取得条件格納クラス
        SnapInfoGetReqBO reqBO = new SnapInfoGetReqBO();

        reqBO.setSnapGid1(request.getSnapGid1());
        reqBO.setSnapGid2(request.getSnapGid2());
        reqBO.setKirokuMdt1(toTimestamp(request.getKirokuMdt1()));
        reqBO.setKirokuMdt2(toTimestamp(request.getKirokuMdt2()));

        MeasSnapInfoGetDAO getDAO =
                    new MeasSnapInfoGetDAO(request.getUserId());

        ret = (List) getDAO.select(conn, reqBO);


        // 比較元・比較先の計測値エラーコードがともに設定されている場合
        // 比較元、比較先の以下の項目を比較し、一つでも異なる場合は２件にして設定する。
        // ※ 比較項目
        //      計測内容CD,計測内容名称
        for (int i = 0; i < ret.size(); i++) {
            MeasSnapInfoGetRsltBO rslt = (MeasSnapInfoGetRsltBO) ret.get(i);

            if (rslt.getMotKeisokuErrCd() != NullValueConstants.INT_NULL
              && rslt.getSakKeisokuErrCd() != NullValueConstants.INT_NULL) {

                if (rslt.getMotKeisokuCd() != rslt.getSakKeisokuCd()
                        || (rslt.getMotKeisokuNm() != null
                                && !rslt.getMotKeisokuNm().equals(rslt.getSakKeisokuNm()))
                        || (rslt.getSakKeisokuNm() != null
                                && !rslt.getSakKeisokuNm().equals(rslt.getMotKeisokuNm()))
                        || !rslt.getMotKeisokuNm().equals(rslt.getSakKeisokuNm())) {

                    MeasSnapInfoGetRsltBO origin = new MeasSnapInfoGetRsltBO();
                    MeasSnapInfoGetRsltBO dest = new MeasSnapInfoGetRsltBO();

                    // 比較元の内容を設定
                    origin.setSotiId(rslt.getSotiId());
                    origin.setMotKeisokuCd(rslt.getMotKeisokuCd());
                    origin.setMotKeisokuNm(rslt.getMotKeisokuNm());
                    origin.setMotKeisokutansisbtCd(rslt.getMotKeisokutansisbtCd());
                    origin.setMotKeisokutaniCd(rslt.getMotKeisokutaniCd());
                    origin.setMotKeisokutaniNm(rslt.getMotKeisokutaniNm());
                    origin.setMotKyokusei(rslt.getMotKyokusei());
                    origin.setMotKeisoku(rslt.getMotKeisoku());
                    origin.setMotKeisokuErrCd(rslt.getMotKeisokuErrCd());
                    origin.setMotKeisokuErrNm(rslt.getMotKeisokuErrNm());

                    // 比較先の内容を設定
                    dest.setSotiId(rslt.getSotiId());
                    dest.setSakKeisokuCd(rslt.getSakKeisokuCd());
                    dest.setSakKeisokuNm(rslt.getSakKeisokuNm());
                    dest.setSakKeisokutansisbtCd(rslt.getSakKeisokutansisbtCd());
                    dest.setSakKeisokutaniCd(rslt.getSakKeisokutaniCd());
                    dest.setSakKeisokutaniNm(rslt.getSakKeisokutaniNm());
                    dest.setSakKyokusei(rslt.getSakKyokusei());
                    dest.setSakKeisoku(rslt.getSakKeisoku());
                    dest.setSakKeisokuErrCd(rslt.getSakKeisokuErrCd());
                    dest.setSakKeisokuErrNm(rslt.getSakKeisokuErrNm());

                    result.add(origin);
                    result.add(dest);
                } else {
                    result.add(rslt);
                }
            } else {
                result.add(rslt);
            }

        }

        return result;
    }


    /**
     * <p>[概 要] 運転時間スナップ情報を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param request 初期情報取得要求電文
     * @return 運転時間スナップ情報
     * @throws SQLException 運転時間スナップ情報の取得に失敗した場合
     */
    private List getOpeTimeSnapInfo(
            DBConnection conn,
            EquipStatCompareInitInfoGetReqMsgBO request)
    throws SQLException {

        // スナップ情報取得条件格納クラス
        SnapInfoGetReqBO reqBO = new SnapInfoGetReqBO();

        reqBO.setSnapGid1(request.getSnapGid1());
        reqBO.setSnapGid2(request.getSnapGid2());
        reqBO.setKirokuMdt1(toTimestamp(request.getKirokuMdt1()));
        reqBO.setKirokuMdt2(toTimestamp(request.getKirokuMdt2()));

        OpeTimeSnapInfoGetDAO getDAO =
                    new OpeTimeSnapInfoGetDAO(request.getUserId());

        return (List) getDAO.select(conn, reqBO);
    }


    /**
     * <p>[概 要] 検出値編集文字列を取得します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn ＤＢコネクション
     * @param kirokuMdt 記録日時
     * @return 検出値編集文字列
     * @throws SQLException 検出値編集文字列の取得に失敗した場合
     */
    private String getSetteiNm(
            DBConnection conn,
            Timestamp kirokuMdt)
    throws SQLException {

        HintClause hintClauseSel = new HintClause();
        SelectClause selClause = new SelectClause();
        WhereClause where = new WhereClause();
        OrderByClause ordClause = new OrderByClause();
        String multCode = new String();

        // ヒント句の設定
        hintClauseSel.setComment(DBUtil.createSelHintComment("MultipurpCodeManager"));

        // 項目
        selClause.column(MultipurpCodeManager.CODE_PROP1);

        // 検索条件
        where.stringColumn("A_MULTCODE_ID").equal(MultipurpCodeManager.DETECT_VALUE);
        where.stringColumn("A_CODE_PROP").equal("1");
        where.timestampColumn("A_YUKO_FROM_DT").lessThanEqual(kirokuMdt);
        where.timestampColumn("A_YUKO_END_DT").greaterThan(kirokuMdt);

        // 処理実行
        Iterator multCdIt = SimpleSQLExecuter.select(conn, "E_MULTIPURP_CODE", selClause,
                        where, ordClause, hintClauseSel).iterator();
        if (multCdIt.hasNext()) {
            multCode = ((String) ((HashMap) multCdIt.next()).get(MultipurpCodeManager.CODE_PROP1));
        } else {
            // 取得できない場合は"？？？？"を返却する。
            multCode = "？？？？";
        }
        return multCode;
    }


    /**
     * <p>[概 要] 実行機能名を返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @return 実行機能名
     */
    public String getFunctionName() {

        return FUNCTION_NAME;

    }


    /**
     * <p>[概 要] 記録日時をTimestamp型に変換して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param str 記録日時
     * @return 記録日時
     */
    private Timestamp toTimestamp(String str) {

        try {
            SimpleDateFormat df = new SimpleDateFormat("yyyyMMddHHmm");
            return new Timestamp(df.parse(str).getTime());
        } catch (ParseException e) {
            return null;
        }

    }
}

/*
 * $Log: EquipStatCompareInitInfoGetBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
