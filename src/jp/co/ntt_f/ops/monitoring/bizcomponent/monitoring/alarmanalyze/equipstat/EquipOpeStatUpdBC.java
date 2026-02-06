package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.equipstat;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KeihoDtSbtFlgConstants;
import jp.co.ntt_f.ops.common.constants.NullValueConstants;
import jp.co.ntt_f.ops.common.constants.SouchiCondConstants;
import jp.co.ntt_f.ops.common.constants.TikiTansiSbtCdConstants;
import jp.co.ntt_f.ops.common.util.db.AbstractUpdateDAO;
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.message.eis.node.items.TikitansiSbtCd;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.EditMsgAlarmInfoBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.EditAlarmInfoList;
import jp.co.nttcom.parts.io.MessageHandlingHelper;

/**
 * <p>[概 要] 設備運転状態更新処理実行クラスです。</p>
 * <p>[詳 細] 電文中の地気端子種別をもとに設備運転状態テーブルを更新します。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7, WebLogic 8.1J</p>
 * <p>[履 歴] 2006/03/28 CWK2-0499 SI2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 島田 文男
 * @author 2006/03/28 伴 宏瑛 CWK2-0499 SI2 バグ修正
 */
final class EquipOpeStatUpdBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: EquipOpeStatUpdBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * "運転可能日時"を算出した値で更新することを表します。
     */
    static final String DT_UPD = "DT_UPD";

    /**
     * "運転可能日時"は更新しないことを表します。
     */
    static final String DT_NOT_UPD = "DT_NOT_UPD";

    /**
     * "運転可能日時"をクリアすることを表します。
     */
    static final String DT_CLEAR = "DT_CLEAR";

    /**
     * レコード自体を更新しないことを表します。
     */
    static final String REC_NOT_UPD = "REC_NOT_UPD";

    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH =
        MessageHandlerUtil.getMessageHandlingHelper(EquipOpeStatUpdBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "設備運転状態更新処理";

    /**
     * レコードを更新しない場合に、装置状態にセットするダミー値です。
     */
    private static final int DUMMY_SOUCHI_COND = NullValueConstants.INT_NULL;


    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public EquipOpeStatUpdBC(BusinessComponentContext context) {
        super(context);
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
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
            throws BusinessComponentException, EscapeBusinessComponentException {

        // 監視装置IDごとにエンジン状態を管理するためのマップです。
        HashMap boMap = new HashMap();
        // 更新処理を行う警報の更新情報を格納します。
        ArrayList paramList = new ArrayList();


        MHH.debug(FUNCTION_NAME + " 開始");

        // コンテキストから警報情報のリストを取り出します。
        EditMsgAlarmInfoBO msg
            = (EditMsgAlarmInfoBO)context.get(MonitoringMsgKeyConstants.EDIT_ALARM_MSG_KEY);
        EditAlarmInfoList alarmList = msg.getEditAlarmInfoList();

        // 電文中の警報情報を順に処理していきます。
        for (int i = 0; i < alarmList.size(); i++) {

            // 判定に使用する項目を取得します。
            AbstractEditAlarmInfoGroup edit = alarmList.get(i);
            int hehu = edit.getHanteiHeHuFlg();                       // 判定後発生・復旧フラグ
            MsgKind msgKind = edit.getAlarmInfoGroup().getMsgKind();  // 電文種別
            TikitansiSbtCd tiki = edit.getAlarmInfoGroup().getTikitansiSbtCd();  // 地気端子種別CD

            // CWK2-0499 SI2 修正開始
            //// 以下の場合のみ、処理を行います。
            //if   ((hehu == HeHuFlgConstants.GENERATING    // 発生・復旧フラグが "発生"
            //    || hehu == HeHuFlgConstants.RESTORATION)  // または             "復旧"
            //        &&                                    //   かつ
            //       !msgKind.isSnmpTrap()                  // 電文種別が "SNMPTrap"ではない
            //        &&
            //      (tiki.isEngWork()           // 地気端子種別CDが "エンジン運転"
            //    || tiki.isEngTrbl()           // または           "エンジン故障"
            //    || tiki.isDischarge())) {     // または           "蓄電池放電"
            // 以下の場合のみ、処理を行います。
            if   ((hehu == HeHuFlgConstants.GENERATING    // 発生・復旧フラグが "発生"
                || hehu == HeHuFlgConstants.RESTORATION)  // または             "復旧"
                    &&                                    //   かつ
                   !msgKind.isSnmpTrap()                  // 電文種別が "SNMPTrap"ではない
                    &&                                    //   かつ
                  (tiki.isEngWork()           // 地気端子種別CDが "エンジン運転"
                || tiki.isDischarge())) {     // または           "蓄電池放電"
            // CWK2-0499 SI2 修正終了

                // 共通警報情報から監視装置IDを取得します。
                String sotiId = edit.getAlarmInfoGroup().getSotiId().getValue();

                // 設備運転状態更新情報BOを作成します。
                EquipStatOpeTimeUpdateBO bo = new EquipStatOpeTimeUpdateBO();
                bo.setTikitansiSbtCd(tiki.getValue());       // 地気端子種別CD
                bo.setSotiId(sotiId);                        // 監視装置ID
                bo.setHeHuFlg(hehu);                         // 発生・復旧フラグ
                bo.setKeihodtSbt(edit.getAlarmInfoGroup().getKeihodtSbt().getValue());  // 警報日時識別
                bo.setTourokuMdt(edit.getTourokuMdt());      // 登録日時(=時計情報)

                // CWK2-0499 SI2 修正開始
                //// 地気端子種別CDが"エンジン運転""エンジン故障"の場合:
                //if (tiki.isEngWork() || tiki.isEngTrbl()) {
                //    // 同じ監視装置の対象警報が電文中に存在する場合、2つの警報の優先順位を判定します。
                //    if (boMap.containsKey(sotiId)) {
                //        EquipStatOpeTimeUpdateBO oldBo
                //            = (EquipStatOpeTimeUpdateBO)boMap.get(sotiId);
                //        bo = checkStatPriority(oldBo, bo);
                //    }
                //    // 優先順位の高いほうに装置状態をセットして、監視装置IDの値をキーにして保存しておきます。
                //    setEquipStatOpeTime(bo);
                //    boMap.put(sotiId, bo);
                // 地気端子種別CDが"エンジン運転"の場合:
                if (tiki.isEngWork()) {

                    // 装置状態をBOにセットして、そのまま更新情報リストに登録します。
                    setEquipStatOpeTime(bo);
                    boMap.put(sotiId, bo);
                // CWK2-0499 SI2 修正終了

                // 地気端子種別CDが"蓄電池放電"の場合：
                } else {

                    // 装置状態をBOにセットして、そのまま更新情報リストに登録します。
                    setEquipStatOpeTime(bo);
                    paramList.add(bo);
                }
            }
        }

        // エンジン状態の更新情報を、すべて更新情報リストに追加します。
        paramList.addAll(boMap.values());

        // 処理対象の警報がなかった場合、更新処理は実行しません。
        if (paramList.isEmpty()) {
            MHH.debug("設備運転状態の更新対象警報はありません。");
            return;
        }

        // 設備運転状態Eを更新します。

        if (MHH.isDebug()) {
            MHH.debug("paramList = " + paramList.toString());
        }

        try {
            int updCnt = updateEquipOpeStat(paramList, context);
            MHH.debug("設備運転状態E: " + updCnt + "件更新しました。");

        } catch (SQLException sqlEx) {
            throw new BusinessComponentException(sqlEx.getMessage(), sqlEx);
        }

        MHH.debug(FUNCTION_NAME + " 終了");
    }

    /**
     * <p>[概 要] 設備運転状態を更新する情報をビジネスオブジェクトに設定します。</p>
     * <p>[詳 細] "装置状態"と"運転可能日時"を条件から判定して設定します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param bo 更新情報を保持するビジネスオブジェクト
     */
    private void setEquipStatOpeTime(EquipStatOpeTimeUpdateBO bo) {

        // BOから判定に使用する値を取り出します。
        int tiki = bo.getTikitansiSbtCd();     // 地気端子種別CD
        int keiho = bo.getKeihodtSbt();        // 警報日時識別
        int hehu = bo.getHeHuFlg();            // 発生・復旧フラグ

        // CWK2-0499 SI2 修正開始
        //if (tiki == TikiTansiSbtCdConstants.ENGINE_OPERATION
        //        || tiki == TikiTansiSbtCdConstants.ENGINE_TROUBLE) {
        //    // 地気端子種別CDが"エンジン運転"または"エンジン故障"の場合：
        //    if (keiho == KeihoDtSbtFlgConstants.CHG_INFO) {
        //        // "地気変化情報"の場合：
        //        if (tiki == TikiTansiSbtCdConstants.ENGINE_OPERATION) {
        //            // "エンジン運転"の場合：
        //            if (hehu == HeHuFlgConstants.GENERATING) {
        //                // "発生"の場合：
        //                bo.setSouchiCond(SouchiCondConstants.RUNNING);   // "運転中"
        //                bo.setUpdOpeCd(DT_UPD);         // "運転可能日時"を算出した値で更新する
        //            } else {
        //                // "復旧"の場合：
        //                bo.setSouchiCond(SouchiCondConstants.STOP);     // "停止中"
        //                bo.setUpdOpeCd(DT_CLEAR);       // "運転可能日時"をクリアする
        //            }
        //        } else {
        //            // "エンジン故障"の場合：
        //            if (hehu == HeHuFlgConstants.GENERATING) {
        //                // "発生"の場合：
        //                bo.setSouchiCond(DUMMY_SOUCHI_COND);   // ダミー値
        //                bo.setUpdOpeCd(REC_NOT_UPD);           // レコード自体を更新しない
        //            } else {
        //                // "復旧"の場合：
        //                bo.setSouchiCond(SouchiCondConstants.STOP);     // "停止中"
        //                bo.setUpdOpeCd(DT_NOT_UPD);     // "運転可能日時"は更新しない
        //            }
        //        }
        //    } else {
        //        // "地気初期情報"の場合：
        //        if (tiki == TikiTansiSbtCdConstants.ENGINE_OPERATION) {
        //            // "エンジン運転"の場合：
        //            if (hehu == HeHuFlgConstants.GENERATING) {
        //                // "発生"の場合：
        //                bo.setSouchiCond(SouchiCondConstants.RUNNING_UNKNOWN);  // "運転中(発生日時不明)"
        //                bo.setUpdOpeCd(DT_CLEAR);       // "運転可能日時"をクリアする
        //            } else {
        //                // "復旧"の場合：
        //                bo.setSouchiCond(SouchiCondConstants.STOP);  // "停止中"
        //                bo.setUpdOpeCd(DT_CLEAR);       // "運転可能日時"をクリアする
        //            }
        //        } else {
        //            // "エンジン故障"の場合：
        //            if (hehu == HeHuFlgConstants.GENERATING) {
        //                // "発生"の場合：
        //                bo.setSouchiCond(DUMMY_SOUCHI_COND);   // ダミー値
        //                bo.setUpdOpeCd(REC_NOT_UPD);           // レコード自体を更新しない
        //            } else {
        //                // "復旧"の場合：
        //                bo.setSouchiCond(SouchiCondConstants.STOP);  // "停止中"
        //                bo.setUpdOpeCd(DT_NOT_UPD);     // "運転可能日時"は更新しない
        //            }
        //        }
        //    }
        if (tiki == TikiTansiSbtCdConstants.ENGINE_OPERATION) {
            // 地気端子種別CDが"エンジン運転"の場合：
            if (keiho == KeihoDtSbtFlgConstants.CHG_INFO) {
                // "地気変化情報"の場合：
                if (hehu == HeHuFlgConstants.GENERATING) {
                    // "発生"の場合：
                    bo.setSouchiCond(SouchiCondConstants.RUNNING);   // "運転中"
                    bo.setUpdOpeCd(DT_UPD);         // "運転可能日時"を算出した値で更新する
                } else {
                    // "復旧"の場合：
                    bo.setSouchiCond(SouchiCondConstants.STOP);     // "停止中"
                    bo.setUpdOpeCd(DT_CLEAR);       // "運転可能日時"をクリアする
                }
            } else {
                // "地気初期情報"の場合：
                if (hehu == HeHuFlgConstants.GENERATING) {
                    // "発生"の場合：
                    bo.setSouchiCond(SouchiCondConstants.RUNNING_UNKNOWN);  // "運転中(発生日時不明)"
                    bo.setUpdOpeCd(DT_CLEAR);       // "運転可能日時"をクリアする
                } else {
                    // "復旧"の場合：
                    bo.setSouchiCond(SouchiCondConstants.STOP);  // "停止中"
                    bo.setUpdOpeCd(DT_CLEAR);       // "運転可能日時"をクリアする
                }
            }
        // CWK2-0499 SI2 修正終了

        } else {
            // 地気端子種別CDが"蓄電池放電"の場合：
            if (keiho == KeihoDtSbtFlgConstants.CHG_INFO) {
                // "地気変化情報"の場合：
                if (hehu == HeHuFlgConstants.GENERATING) {
                    // "発生"の場合：
                    bo.setSouchiCond(SouchiCondConstants.RUNNING);  // "放電中"
                    bo.setUpdOpeCd(DT_UPD);         // "運転可能日時"を算出した値で更新する
                } else {
                    // "復旧"の場合：
                    bo.setSouchiCond(SouchiCondConstants.STOP);     // "放電なし"
                    bo.setUpdOpeCd(DT_CLEAR);       // "運転可能日時"をクリアする
                }
            } else {
                // "地気初期情報"の場合：
                if (hehu == HeHuFlgConstants.GENERATING) {
                    // "発生"の場合：
                    bo.setSouchiCond(SouchiCondConstants.RUNNING_UNKNOWN);  // "放電中(発生日時不明)"
                    bo.setUpdOpeCd(DT_CLEAR);       // "運転可能日時"をクリアする
                } else {
                    // "復旧"の場合：
                    bo.setSouchiCond(SouchiCondConstants.STOP);     // "放電なし"
                    bo.setUpdOpeCd(DT_CLEAR);       // "運転可能日時"をクリアする
                }
            }
        }
    }

    // CWK2-0499 SI2 修正開始
    ///**
    // * <p>[概 要] 同じ監視装置で複数のエンジン状態変化があった場合の優先順位を判定します。</p>
    // * <p>[詳 細] "装置状態"と"運転可能日時"を条件から判定して設定します。</p>
    // * <p>[備 考] 特にありません。</p>
    // * @param firstBo 更新情報を保持するビジネスオブジェクト(旧)
    // * @param lastBo 更新情報を保持するビジネスオブジェクト(新)
    // * @return 優先順位が高いほうのビジネスオブジェクト
    // * @throws BusinessComponentException 業務ロジック実行に失敗した場合
    // */
    //private EquipStatOpeTimeUpdateBO checkStatPriority(
    //        EquipStatOpeTimeUpdateBO firstBo,
    //        EquipStatOpeTimeUpdateBO lastBo
    //) throws BusinessComponentException {

    //    // 返値となるBOを格納します。
    //    EquipStatOpeTimeUpdateBO retBO = null;

    //    // BOから判定に必要な情報を取り出します。
    //    int firstTiki = firstBo.getTikitansiSbtCd();     // 地気端子種別CD(旧)
    //    int firstHehu = firstBo.getHeHuFlg();            // 発生・復旧フラグ(旧)
    //    int lastTiki = lastBo.getTikitansiSbtCd();       // 地気端子種別CD(新)
    //    int lastHehu = lastBo.getHeHuFlg();              // 発生・復旧フラグ(新)

    //    // 定数を短い名前の変数に格納しておきます。
    //    final int work = TikiTansiSbtCdConstants.ENGINE_OPERATION;
    //    final int trbl = TikiTansiSbtCdConstants.ENGINE_TROUBLE;
    //    final int gen = HeHuFlgConstants.GENERATING;
    //    final int rest = HeHuFlgConstants.RESTORATION;


    //    // "エンジン運転：復旧"と"エンジン故障：発生"の組み合わせの場合："エンジン故障：発生"のほうが優先
    //    if (firstTiki == work && firstHehu == rest            // (旧)が"エンジン運転：復旧"で
    //            && lastTiki == trbl && lastHehu == gen) {     // (新)が"エンジン故障：発生"の場合
    //        retBO = lastBo;                                   // (新)が優先になります
    //    } else if (firstTiki == trbl && firstHehu == gen      // (旧)が"エンジン故障：発生"で
    //            && lastTiki == work && lastHehu == rest) {    // (新)が"エンジン運転：復旧"の場合
    //        retBO = firstBo;                                  // (旧)が優先になります

    //    // "エンジン運転：発生"と"エンジン故障：復旧"の組み合わせの場合："エンジン運転：発生"のほうが優先
    //    } else if (firstTiki == work && firstHehu == gen      // (旧)が"エンジン運転：発生"で
    //            && lastTiki == trbl && lastHehu == rest) {    // (新)が"エンジン故障：復旧"の場合
    //        retBO = firstBo;                                  // (旧)が優先になります
    //    } else if (firstTiki == trbl && firstHehu == rest     // (旧)が"エンジン故障：復旧"で
    //            && lastTiki == work && lastHehu == gen) {     // (新)が"エンジン運転：発生"の場合
    //        retBO = lastBo;                                   // (新)が優先になります

    //    // "エンジン運転：発生"と"エンジン故障：発生"の組み合わせの場合："エンジン故障：発生"のほうが優先
    //    } else if (firstTiki == work && firstHehu == gen      // (旧)が"エンジン運転：発生"で
    //            && lastTiki == trbl && lastHehu == gen) {     // (新)が"エンジン故障：発生"の場合
    //        retBO = lastBo;                                   // (新)が優先になります
    //    } else if (firstTiki == trbl && firstHehu == gen      // (旧)が"エンジン故障：発生"で
    //            && lastTiki == work && lastHehu == gen) {     // (新)が"エンジン運転：発生"の場合
    //        retBO = firstBo;                                  // (旧)が優先になります

    //    // "エンジン運転：復旧"と"エンジン故障：復旧"の組み合わせの場合："エンジン運転：復旧"のほうが優先
    //    } else if (firstTiki == work && firstHehu == rest     // (旧)が"エンジン運転：復旧"で
    //            && lastTiki == trbl && lastHehu == rest) {    // (新)が"エンジン故障：復旧"の場合
    //        retBO = firstBo;                                  // (旧)が優先になります
    //    } else if (firstTiki == trbl && firstHehu == rest     // (旧)が"エンジン故障：復旧"で
    //            && lastTiki == work && lastHehu == rest) {    // (新)が"エンジン運転：復旧"の場合
    //        retBO = lastBo;                                   // (新)が優先になります

    //    // 新旧が同じ組み合わせだった場合：どちらでも可。
    //    } else if (firstTiki == work && firstHehu == gen      // (旧)が"エンジン運転：発生"で
    //            && lastTiki == work && lastHehu == gen) {     // (新)が"エンジン運転：発生"の場合
    //        retBO = lastBo;                                   // とりあえず(新)を返します。
    //    } else if (firstTiki == work && firstHehu == rest     // (旧)が"エンジン運転：復旧"で
    //            && lastTiki == work && lastHehu == rest) {    // (新)が"エンジン運転：復旧"の場合
    //        retBO = lastBo;                                   // とりあえず(新)を返します。
    //    } else if (firstTiki == trbl && firstHehu == gen      // (旧)が"エンジン故障：発生"で
    //            && lastTiki == trbl && lastHehu == gen) {     // (新)が"エンジン故障：発生"の場合
    //        retBO = lastBo;                                   // とりあえず(新)を返します。
    //    } else if (firstTiki == trbl && firstHehu == rest     // (旧)が"エンジン故障：復旧"で
    //            && lastTiki == trbl && lastHehu == rest) {    // (新)が"エンジン故障：復旧"の場合
    //        retBO = lastBo;                                   // とりあえず(新)を返します。

    //    // 上記以外の組み合わせパターンはありえないはずです。返値はNULLとします(あとでエラーになります)。
    //    } else {
    //        MHH.debug("ありえない警報の組み合わせです。");
    //    }


    //    return retBO;
    //}
    // CWK2-0499 SI2 修正終了

    /**
     * <p>[概 要] 設備運転状態Eを更新します。</p>
     * <p>[詳 細] "装置状態"と"運転可能日時"を更新します。</p>
     * <p>[備 考] 特にありません。</p>
     * @param paramList 更新情報のリスト
     * @param context 共有オブジェクト格納オブジェクト
     * @return 更新件数
     * @throws SQLException ＤＢアクセスエラー発生時
     */
    private int updateEquipOpeStat(
            ArrayList paramList,
            BusinessComponentContext context)
        throws SQLException {

        // 返値です。
        int updCnt = 0;

        // コンテキストからDB接続を取り出します。
        DBConnection conn = (DBConnection)context.get(DB_CONNECTION_KEY);
        // 更新用DAOです。
        AbstractUpdateDAO dao = new EquipStatOpeTimeUpdateDAO();

        for (int i = 0; i < paramList.size(); i++) {

            EquipStatOpeTimeUpdateBO param = (EquipStatOpeTimeUpdateBO)paramList.get(i);

            String updOpeCd = param.getUpdOpeCd();
            // "レコード自体を更新しない"場合
            if (updOpeCd.equals(EquipOpeStatUpdBC.REC_NOT_UPD)) {
                continue;
            }

            updCnt += dao.update(conn, param);
        }

        return updCnt;
    }

}

/*
 * $Log: EquipOpeStatUpdBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
