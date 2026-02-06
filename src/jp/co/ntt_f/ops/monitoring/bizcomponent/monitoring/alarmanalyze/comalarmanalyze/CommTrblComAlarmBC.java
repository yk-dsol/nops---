package jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.alarmanalyze.comalarmanalyze;

import java.sql.SQLException;
import java.util.Iterator;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.constants.HeHuFlgConstants;
import jp.co.ntt_f.ops.common.constants.KyoyuFlgConstants;
import jp.co.ntt_f.ops.common.constants.TushinCFlgConstants;
//CWK2-0064 PT2 追加行
import jp.co.ntt_f.ops.message.eis.node.items.MsgKind;
import jp.co.ntt_f.ops.monitoring.bizcomponent.monitoring.common.AbstractMonitorMonitoringBC;
import jp.co.ntt_f.ops.monitoring.common.constants.MonitoringMsgKeyConstants;
import jp.co.ntt_f.ops.monitoring.common.message.ComAlarmNoticeBO;
import jp.co.ntt_f.ops.monitoring.common.message.common.AbstractEditAlarmInfoGroup;
import jp.co.ntt_f.ops.monitoring.common.message.group.ComAlarmNoticeGroup;
import jp.co.nttcom.parts.io.MessageHandlingHelper;


/**
 * <p>[概 要] 通信異常共有警報処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/7/21 CWK2-0064 PT2 対応。</p>
 * <p>Copyright(c) 2005 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 山中 泉
 * @author 2006/07/21 津崎 真一 CWK2-0064 PT2 故障対応
 */
public final class CommTrblComAlarmBC extends AbstractMonitorMonitoringBC {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: CommTrblComAlarmBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "通信異常共有警報処理";

    /**
     * 機能ＩＤです。
     */
    private static final String FUNCTION_ID = "A1009";

    /**
     * 共有判定フラグ（なし）です。
     */
    private static final int COMJUDGE_FLG_NO = 0;

    /**
     * 共有判定フラグ（ＭＵＲＥ）です。
     */
    private static final int COMJUDGE_FLG_MURE = 1;

    /**
     * 共有判定フラグ（ＲＥ）です。
     */
    private static final int COMJUDGE_FLG_RE = 2;

    /**
     * 共有判定フラグ（ＵＮＩＴ）です。
     */
    private static final int COMJUDGE_FLG_UNIT = 3;


    /**
     * メッセージ出力変数です。
     */
    private static final MessageHandlingHelper MHH = MessageHandlerUtil
                    .getMessageHandlingHelper(CommTrblComAlarmBC.class);

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public CommTrblComAlarmBC(BusinessComponentContext context) {

        super(context);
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


        if (MHH.isDebug()) {
            MHH.debug("通信異常共有警報処理を開始します。");
        }

        // 警報情報を取得する
        AbstractEditAlarmInfoGroup group = (AbstractEditAlarmInfoGroup) context
                        .get(MonitoringMsgKeyConstants.EDIT_ALARM_GROUP_KEY);

        // 共有警報通知電文を取得する
        ComAlarmNoticeBO comAlarmNoticeBO =
            (ComAlarmNoticeBO) context.get(MonitoringMsgKeyConstants.COM_ALARM_NOTICE_KEY);

        if (MHH.isDebug()) {
            MHH.debug("取得した警報情報：" + group);
        }

        try {
            // コネクション取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            // 共有判定フラグ
            int comJudgeFlg = COMJUDGE_FLG_NO;

            Iterator mureIt = null;
            Iterator reIt = null;
            Iterator unitIt = null;
            
// CWK2-0064 PT2 追加開始
            // 電文種別取得
            MsgKind msgKind = group.getAlarmInfoGroup().getMsgKind();
// CWK2-0064 PT2 追加終了

// CWK2-0064 PT2 追加行
            if (msgKind.isMureComm() || msgKind.isSubstrtTrbl()){
                // MURE通信異常・基盤異常警報の共有判定
                MureCommTrblBaseTrblAlarmComJudgeBO paramBo = new MureCommTrblBaseTrblAlarmComJudgeBO();
                paramBo.setCenterDivId(group.getAlarmInfoGroup().getSotiId().getValue());
                MureCommTrblBaseTrblAlarmComJudgeDAO dao = new MureCommTrblBaseTrblAlarmComJudgeDAO(null);
                mureIt = dao.select(conn, paramBo).iterator();
    
                if (mureIt.hasNext()) {
                    if (MHH.isDebug()) {
                        MHH.debug("【センタ接続装置配下の共有ビル有り】");
                    }
                    // 該当データが存在した場合は共有有りと判断
                    comJudgeFlg = COMJUDGE_FLG_MURE;
                }
// CWK2-0064 PT2 追加行
            }else if(msgKind.isREComm() || msgKind.isRegulation()){
                // 上位で共有判定のデータが存在しない場合
                if (comJudgeFlg == COMJUDGE_FLG_NO) {
    
                    // RE通信異常警報の共有判定
                    RECommTrblAlarmComJudgeBO reBo = new RECommTrblAlarmComJudgeBO();
                    reBo.setXferId(group.getAlarmInfoGroup().getSotiId().getValue());
                    RECommTrblAlarmComJudgeDAO reDao = new RECommTrblAlarmComJudgeDAO(null);
                    reIt = reDao.select(conn, reBo).iterator();
    
                    if (reIt.hasNext()) {
                        if (MHH.isDebug()) {
                            MHH.debug("【情報転送装置配下の共有ビル有り】");
                        }
                        // 該当データが存在した場合は共有有りと判断
                        comJudgeFlg = COMJUDGE_FLG_RE;
                    }
                }
// CWK2-0064 PT2 追加行
            }else if(msgKind.isUnitComm()){
                // 上位で共有判定のデータが存在しない場合
                if (comJudgeFlg == COMJUDGE_FLG_NO) {
    
                    // UNIT通信異常警報の共有判定
                    UnitCommTrblAlarmComJudgeBO unitBo = new UnitCommTrblAlarmComJudgeBO();
                    unitBo.setXferunitId(group.getAlarmInfoGroup().getSotiId().getValue());
                    UnitCommTrblAlarmComJudgeDAO unitDao = new UnitCommTrblAlarmComJudgeDAO(null);
                    unitIt = unitDao.select(conn, unitBo).iterator();
    
                    if (unitIt.hasNext()) {
                        if (MHH.isDebug()) {
                            MHH.debug("【情報転送装置ユニット配下の共有ビル有り】");
                        }
                        // 該当データが存在した場合は共有有りと判断
                        comJudgeFlg = COMJUDGE_FLG_UNIT;
                    }
                }
// CWK2-0064 PT2 追加行
            }

            // 編集用警報情報の編集
            if (comJudgeFlg != COMJUDGE_FLG_NO) {
                // 共有フラグに共有あり"1"をセット
                group.setKyoyuFlg(KyoyuFlgConstants.EXIST);
            } else {
                // 共有フラグに共有なし"0"をセット
                group.setKyoyuFlg(KyoyuFlgConstants.NONE);
            }

            // 判定後発生・復旧フラグが「発生」の場合
            if (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {

                // 通信異常マスクが「マスクなし」で共有ビルがある場合
                if (group.getTushincFlg() == TushinCFlgConstants.NORMAL) {
                    // MURE通信異常・基盤異常警報
                    if (comJudgeFlg == COMJUDGE_FLG_MURE) {
                        //共有ビルの数分処理を繰り返す
                        while (mureIt.hasNext()) {
                            // 共有判定を取得
                            MureCommTrblBaseTrblAlarmComJudgeBO row
                                = (MureCommTrblBaseTrblAlarmComJudgeBO) mureIt.next();
                            // 共有警報登録
                            comAlarmEntry(conn, group, row.getBillId());
                            // 共有警報通知情報の編集
                            comAlarmNoticeBoEdit(group, comAlarmNoticeBO,
                                    row.getBillId(), row.getSitenCd(), row.getEigyoCd(), row.getScCd());
                        }
                    // RE通信異常警報
                    } else if (comJudgeFlg == COMJUDGE_FLG_RE) {
                        //共有ビルの数分処理を繰り返す
                        while (reIt.hasNext()) {
                            // 共有判定を取得
                            RECommTrblAlarmComJudgeBO row
                                = (RECommTrblAlarmComJudgeBO) reIt.next();
                            // 共有警報登録
                            comAlarmEntry(conn, group, row.getBillId());
                            // 共有警報通知情報の編集
                            comAlarmNoticeBoEdit(group, comAlarmNoticeBO,
                                row.getBillId(), row.getSitenCd(), row.getEigyoCd(), row.getScCd());
                        }
                    // UNIT通信異常警報
                    } else if (comJudgeFlg == COMJUDGE_FLG_UNIT) {
                        //共有ビルの数分処理を繰り返す
                        while (unitIt.hasNext()) {
                            // 共有判定を取得
                            UnitCommTrblAlarmComJudgeBO row
                                = (UnitCommTrblAlarmComJudgeBO) unitIt.next();
                            // 共有警報登録
                            comAlarmEntry(conn, group, row.getBillId());
                            // 共有警報通知情報の編集
                            comAlarmNoticeBoEdit(group, comAlarmNoticeBO,
                                row.getBillId(), row.getSitenCd(), row.getEigyoCd(), row.getScCd());
                        }
                    }
                }
            }

            // 判定後発生・復旧フラグが「復旧」の場合
            if (group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {

                // 電文種別が「MURE通信異常」又は「基盤異常」又は「業務規制」で共有ビルがある場合
                if ((group.getAlarmInfoGroup().getMsgKind().isMureComm()
                                || group.getAlarmInfoGroup().getMsgKind().isSubstrtTrbl()
                                || group.getAlarmInfoGroup().getMsgKind().isRegulation())) {
                    if (comJudgeFlg == COMJUDGE_FLG_MURE) {
                        //共有ビルの数分処理を繰り返す
                        while (mureIt.hasNext()) {

                            // 共有判定を取得
                            MureCommTrblBaseTrblAlarmComJudgeBO row
                                = (MureCommTrblBaseTrblAlarmComJudgeBO) mureIt.next();

                            // 共有警報通知情報の編集
                            comAlarmNoticeBoEdit(group, comAlarmNoticeBO,
                                row.getBillId(), row.getSitenCd(), row.getEigyoCd(), row.getScCd());
                        }

                        // 共有警報の削除
                        comAlarmDelete(conn, group);
                    } else if (comJudgeFlg == COMJUDGE_FLG_RE) {
                        //共有ビルの数分処理を繰り返す
                        while (reIt.hasNext()) {

                            // 共有判定を取得
                            RECommTrblAlarmComJudgeBO row
                                = (RECommTrblAlarmComJudgeBO) reIt.next();

                            // 共有警報通知情報の編集
                            comAlarmNoticeBoEdit(group, comAlarmNoticeBO,
                                row.getBillId(), row.getSitenCd(), row.getEigyoCd(), row.getScCd());
                        }

                        // 共有警報の削除
                        comAlarmDelete(conn, group);
                    }
                }
            }

            if (MHH.isDebug()) {
                MHH.debug("通信異常共有警報処理を終了します。");
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
    }

    /**
     * <p>[概 要] 共有警報の登録を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn DBコネクション
     * @param group 警報情報
     * @param billId ビルID
     * @throws SQLException データベースアクセスに失敗した場合
     */
    private void comAlarmEntry(DBConnection conn, AbstractEditAlarmInfoGroup group,
                               String billId) throws SQLException {

        // 共有警報の登録
        ComAlarmEntryBO paramBo = new ComAlarmEntryBO();
        ComAlarmEntryDAO dao = new ComAlarmEntryDAO(null);

        //警報ＩＤ
        paramBo.setKeihoId(group.getKeihoId());
        //ビルＩＤ
        paramBo.setBillId(billId);  //子ビルと判定されたビルID
        //監視装置ＩＤ
        paramBo.setSotiId(group.getAlarmInfoGroup().getSotiId().getValue());
        //警報種別ＣＤ
        paramBo.setKeihousbtCd(group.getAlarmInfoGroup().getKeihouSbtCd().getValue());
        //地気端子種別ＣＤ
        paramBo.setTikitansisbtCd(group.getAlarmInfoGroup().getTikitansiSbtCd().getValue());
        //停電マスクフラグ
        paramBo.setTidenmskFlg(group.getAlarmInfoGroup().getTidenMskFlg().getValue());
        //警報マスクフラグ
        paramBo.setKeihoMskFlg(group.getAlarmInfoGroup().getKeihoMskFlg().getValue());
        //警報識別CD
        paramBo.setKeihoSibtCd(group.getAlarmInfoGroup().getKeihoSibtCd().getValue());
        //警報識別詳細CD
        paramBo.setKeihoSistCd(group.getAlarmInfoGroup().getKeihoSistCd().getValue());
        //レコード更新者
        paramBo.setRecUpdateId(FUNCTION_ID);
        dao.insert(conn, paramBo);

    }


    /**
     * <p>[概 要] 共有警報の削除を行います。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param conn コネクション
     * @param group 警報情報
     * @throws SQLException データベースアクセスエラーが発生した場合
     */
    private void comAlarmDelete(DBConnection conn, AbstractEditAlarmInfoGroup group)
                    throws SQLException {

        // 共有警報の削除
        ComAlarmDeleteBO paramBo = new ComAlarmDeleteBO();
        ComAlarmDeleteDAO dao = new ComAlarmDeleteDAO(null);

        paramBo.setKeihoId(group.getHAKeihoId()); //警報ID

        dao.delete(conn, paramBo);

    }

    /**
     * <p>[概 要] 共有警報通知電文を編集します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param group 受信した警報情報
     * @param bo 共有警報通知電文
     * @param billId ビルＩＤ
     * @param sitenCd ブロック支店ＣＤ
     * @param eigyoCd 県域支店ＣＤ
     * @param scCd サービスセンタＣＤ
     */
    private void comAlarmNoticeBoEdit(AbstractEditAlarmInfoGroup group,
                                      ComAlarmNoticeBO bo,
                                      String billId,
                                      int sitenCd,
                                      int eigyoCd,
                                      int scCd) {

        // 共有警報通知情報の編集
        ComAlarmNoticeGroup comGroup = new ComAlarmNoticeGroup();
        //ブロック支店ＣＤ
        comGroup.setSitenCd(sitenCd);
        //県域支店ＣＤ
        comGroup.setEigyoCd(eigyoCd);
        //サービスセンタＣＤ
        comGroup.setScCd(scCd);
        //ビルＩＤ
        comGroup.setBillId(billId);
        //発生警報ＩＤ
        if (group.getHanteiHeHuFlg() == HeHuFlgConstants.GENERATING) {
            //判定後発生・復旧フラグ = 発生の場合は、警報ＩＤをセット
            comGroup.setGenId(group.getKeihoId());
        } else if (group.getHanteiHeHuFlg() == HeHuFlgConstants.RESTORATION) {
            //判定後発生・復旧フラグ = 復旧の場合は、発生中警報ＩＤをセット
            comGroup.setGenId(group.getHAKeihoId());
        }
        //発生・復旧フラグに判定後発生・復旧フラグをセット
        comGroup.setHeHuFlg(group.getHanteiHeHuFlg());
        //監視装置ＩＤ
        comGroup.setSotiId(group.getAlarmInfoGroup().getSotiId().getValue());
        //監視設備資産管理会社ＣＤに資産管理会社ＣＤ（装置）をセット
        comGroup.setSSisnkaiCd(group.getAlarmInfoGroup().getSisnkaiSoCd().getValue());
        //警報種別ＣＤ
        comGroup.setKeihousbtCd(group.getAlarmInfoGroup().getKeihouSbtCd().getValue());
        //地気端子種別ＣＤ
        comGroup.setTikitansisbtCd(group.getAlarmInfoGroup().getTikitansiSbtCd().getValue());
        //Ｍ計・簡易ＲＥ種別フラグ
        comGroup.setMbFlg(group.getAlarmInfoGroup().getMbFlg().getValue());
        //停電マスクフラグ
        comGroup.setTidenmskFlg(group.getAlarmInfoGroup().getTidenMskFlg().getValue());
        //警報マスクフラグ
        comGroup.setKeihoMskFlg(group.getAlarmInfoGroup().getKeihoMskFlg().getValue());
        //警報識別ＣＤ
        comGroup.setKeihoSibtCd(group.getAlarmInfoGroup().getKeihoSibtCd().getValue());
        //警報識別詳細ＣＤ
        comGroup.setKeihoSistCd(group.getAlarmInfoGroup().getKeihoSistCd().getValue());

        bo.getComAlarmNoticeList().add(comGroup);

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

}

/*
 * $Log: CommTrblComAlarmBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 */
