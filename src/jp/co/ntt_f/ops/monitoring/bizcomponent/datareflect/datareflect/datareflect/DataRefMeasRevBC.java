package jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.datareflect;

import java.sql.SQLException;
import java.sql.Timestamp;
//CW22-0074SI追加行
import java.util.Collection;
import java.util.Iterator;
//CW22-0074SI追加行
import java.util.Map;

import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentContext;
import jp.co.ntt_f.ops.base.bizcomponent.BusinessComponentException;
import jp.co.ntt_f.ops.base.bizcomponent.EscapeBusinessComponentException;
import jp.co.ntt_f.ops.base.util.db.DBConnection;
import jp.co.ntt_f.ops.base.util.log.MessageHandlerUtil;
import jp.co.ntt_f.ops.common.bizcomponent.data.DataSakuseiBO;
import jp.co.ntt_f.ops.monitoring.bizcomponent.base.AbstractMonitoringBusinessComponent;
//CW22-0074SI追加行
import jp.co.ntt_f.ops.monitoring.bizcomponent.datareflect.datareflect.initloadrequest.BillIdGetBO;
import jp.co.nttcom.parts.io.MessageHandlingHelper;
import jp.co.ntt_f.ops.common.constants.KeihoSistCdConstants;
import jp.co.ntt_f.ops.common.util.db.MultipurpCodeManager;

/**
 * <p>[概 要] データ作成中計測値補正処理クラスです。</p>
 * <p>[詳 細] 特にありません。</p>
 * <p>[備 考] 特にありません。</p>
 * <p>[環 境] Java2SDK 1.4.2, Raspberry 1.3.7</p>
 * <p>[履 歴] 2006/12/20 v2_2-28新規</p>
 * <p>[履 歴] 2007/03/02 CW22-0074SI バグ修正</p>
 * <p>[履 歴] 2007/03/24 CW22-0207SI バグ修正</p>
 * <p>Copyright(c) 2007 NTT FACILITIES. All rights reserved.</p>
 * <p>$Revision: 1.1.1.1 $</p>
 * @author 増子 涼介 v2_2-28初版
 * @author 増子 涼介 CW22-0074SI バグ修正
 * @author 大久保 彰 CW22-0207SI バグ修正
 */
public final class DataRefMeasRevBC extends AbstractMonitoringBusinessComponent {

    /**
     * 履歴情報格納変数です。
     */
    private static final String rcsid = "$Id: DataRefMeasRevBC.java,v 1.1.1.1 2017/04/26 10:02:11 cvs Exp $";

    /**
     * デバッグログの出力を行うための MessageHandlingHelper です。
     */
    private static final MessageHandlingHelper MHH
        = MessageHandlerUtil.getMessageHandlingHelper(DataRefMeasRevBC.class);

    /**
     * 実行機能名です。
     */
    private static final String FUNCTION_NAME = "データ作成中計測値補正処理";

    //CW-0207SI追加開始
    /**
     * 60秒を示します。
     */
    private static final long SECOND = 60L;

    /**
     * ミリ秒を示します。
     */
    private static final long MILISECOND = 1000L;
    //CW-0207SI追加終了

    /**
     * <p>[概 要] コンストラクタです。 </p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     */
    public DataRefMeasRevBC(BusinessComponentContext context) {
        super(context);
    }

    /**
     * <p>[概 要] コンポーネントのメイン処理です。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param context 共有オブジェクト格納オブジェクト
     * @throws BusinessComponentException  業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException  業務ロジック実行に失敗した場合
     */
    protected void doMain(BusinessComponentContext context)
        throws BusinessComponentException, EscapeBusinessComponentException {

        if (MHH.isDebug()) {
            MHH.debug("＿★★★" + FUNCTION_NAME + " 開始★★★＿");
        }

        DataSakuseiBO dbo = null;
        dbo = (DataSakuseiBO)context.get(DataSakuseiBO.DATASAKUSEI_MESSAGE_KEY);

        //検索条件用のBOを生成します。
        DataRefMeasRevSelectBO dataRefMeasRevSelectBO = new DataRefMeasRevSelectBO();
        if (MHH.isDebug()) {
            MHH.debug("【検索条件用のＢＯを生成します】" + dataRefMeasRevSelectBO.toString());
        }

        //検索条件格納用のBOを生成します。
        DataRefMeasRevSelectKeisokuBO dataRefMeasRevSelectKeisokuBO = new DataRefMeasRevSelectKeisokuBO();

        //検索結果格納用のBOを生成します。
        DataRefMeasRevResultKeisokuBO resultKeisokuBO = new DataRefMeasRevResultKeisokuBO();

        //情報転送装置ＩＤを設定します。
        dataRefMeasRevSelectBO.setXferId(dbo.getDataSatblId());
        //データ要求日時を設定します。
        //CW22-0207SI行削除
        //dataRefMeasRevSelectBO.setDataSaDt(dbo.getDataSaDt());

        try {
            //コネクション取得
            DBConnection conn = (DBConnection) context.get(DB_CONNECTION_KEY);

            //CW22-0207SI追加開始
            // 汎用コードマスタから補助時間(60分)を取得する

            if (MHH.isDebug()) {
                MHH.debug("【データ要求日時(変更前)】" + dbo.getDataSaDt());
            }

            long hojyoTime = MultipurpCodeManager.getTimerProperty(conn,
                    MultipurpCodeManager.MAKEREQDT_ASSIST,
                    "1", MultipurpCodeManager.CODE_PROP1, 60);

            //DataSaDtより、60分前の時間を計算・取得
            Timestamp khatuDt = new Timestamp(dbo.getDataSaDt().getTime()
                    - (hojyoTime * SECOND * MILISECOND));

            //データ要求日時を設定します。
            dataRefMeasRevSelectBO.setDataSaDt(khatuDt);

            if (MHH.isDebug()) {
                MHH.debug("【データ要求日時(変更後)】" + dataRefMeasRevSelectBO.getDataSaDt());
            }
            //CW22-0207SI追加終了

            DataRefMeasRevSelectDAO dao = new DataRefMeasRevSelectDAO(null);
            Iterator it = dao.select(conn, dataRefMeasRevSelectBO).iterator();

            while (it.hasNext()) {
                DataRefMeasRevSelectKeisokuDAO keisokuDao = new DataRefMeasRevSelectKeisokuDAO(null);

                //計測値更新対象の検索結果を格納するクラス
                DataRefMeasRevResultBO row = (DataRefMeasRevResultBO) it.next();
                if (MHH.isDebug()) {
                    MHH.debug("【ResultBOに値が入っているか確認します】" + row.toString());
                }

                //検索パラメータを設定します。
                dataRefMeasRevSelectKeisokuBO.setSotiId(row.getSotiId());
                dataRefMeasRevSelectKeisokuBO.setKeisokuCd(row.getKeisokuCd());

                if (MHH.isDebug()) {
                    MHH.debug("【SelectKeisokuBOに値が入っているか確認します】" + dataRefMeasRevSelectKeisokuBO.toString());
                }

                //検索結果を取得します。
                Iterator resultIt = keisokuDao.select(conn, dataRefMeasRevSelectKeisokuBO).iterator();

                //検索結果を格納します。
                if (resultIt.hasNext()) {
                    resultKeisokuBO = (DataRefMeasRevResultKeisokuBO)resultIt.next();
                }

                //最新のしきい値設定値を更新する更新条件格納クラス
                DataRefMeasRevUpdateBO updateBo = new DataRefMeasRevUpdateBO();
                if (MHH.isDebug()) {
                    MHH.debug("【UpdateBOに値が入っているか確認します】" + updateBo.toString());
                }
                //しきい値設定値更新処理
                DataRefMeasRevUpdateDAO dataRefMeasRevUpdateDAO = new DataRefMeasRevUpdateDAO(null);

                if (row.getKeihoSistCd() == KeihoSistCdConstants.MONITOR_MAX) {
                    //警報識別詳細ＣＤが監視上限の場合
                    updateBo.setSikiValue(resultKeisokuBO.getKnUpValue());
                    updateBo.setTaishoFlg(resultKeisokuBO.getKnUpFlg());
                    updateBo.setSetteiJyotaisbtCd(JudgeSikiValue(resultKeisokuBO, row.getKeihoSistCd()));
                } else if (row.getKeihoSistCd() == KeihoSistCdConstants.MONITOR_MIN) {
                    //警報識別詳細ＣＤが監視下限の場合
                    updateBo.setSikiValue(resultKeisokuBO.getKnDnValue());
                    updateBo.setTaishoFlg(resultKeisokuBO.getKnDnFlg());
                    updateBo.setSetteiJyotaisbtCd(JudgeSikiValue(resultKeisokuBO, row.getKeihoSistCd()));
                } else if (row.getKeihoSistCd() == KeihoSistCdConstants.MAINTENANCE_MAX) {
                    //警報識別詳細ＣＤが保全上限の場合
                    updateBo.setSikiValue(resultKeisokuBO.getHzUpValue());
                    updateBo.setTaishoFlg(resultKeisokuBO.getHzUpFlg());
                    updateBo.setSetteiJyotaisbtCd(JudgeSikiValue(resultKeisokuBO, row.getKeihoSistCd()));
                } else {
                    //警報識別詳細ＣＤが保全下限の場合
                    updateBo.setSikiValue(resultKeisokuBO.getHzDnValue());
                    updateBo.setTaishoFlg(resultKeisokuBO.getHzDnFlg());
                    updateBo.setSetteiJyotaisbtCd(JudgeSikiValue(resultKeisokuBO, row.getKeihoSistCd()));
                }

                //警報計測値履歴ＩＤ
                updateBo.setKeisokuRid(row.getKeisokuRid());
                if (MHH.isDebug()) {
                    MHH.debug("【UpdateBOに値が入っているか確認します】" + updateBo.toString());
                }
                //レコードをロックして、しきい値設定値更新処理を行います
                dataRefMeasRevUpdateDAO.update(conn, updateBo, true);

                //CW22-0074SI変更開始
                BillIdGetBO billReq = (BillIdGetBO)context.get(BillIdGetBO.PARAM_KEY);
                Map initLdbilIdMap = billReq.getInitLdbillId();
                initLdbilIdMap.put(row.getBillId(), row.getBillId());
                billReq.setInitLdbillId(initLdbilIdMap);
                context.put(BillIdGetBO.PARAM_KEY, billReq);
                if (MHH.isDebug()) {
                    MHH.debug("【初期ロード対象ビル情報保持用マップ:】" + initLdbilIdMap.toString());
                    MHH.debug("【ビルID取得格納クラス：】" + billReq.toString());
                }
                //CW22-0074SI変更終了
            }
        } catch (SQLException e) {
            throw new BusinessComponentException(e.getMessage(), e);
        }
        //CW22-0074SI変更開始
        if (MHH.isDebug()) {
            MHH.debug("＿★★★" + FUNCTION_NAME + " 終了★★★＿");
        }
        //CW22-0074SI変更終了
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
     * <p>[概 要] 設定値状態識別ＣＤの値を判定して返します。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 対象フラグが対象の場合に、設定値状態識別ＣＤを「通常：０」に返します。</p>
     *            最新のしきい値設定値が求められなかった場合、及びしきい値対象</p>
     *            フラグが解除されている場合は「設定値解除：２」を返します。</p>
     * @param row
     * @param keihoSistCd 警報識別詳細ＣＤ
     * @return retcd
     */
    private int JudgeSikiValue(DataRefMeasRevResultKeisokuBO row, int keihoSistCd) {

        int retcd = 0;

        if (MHH.isDebug()) {
            MHH.debug("警報識別詳細ＣＤ【" + keihoSistCd + "】");
        }

        if (keihoSistCd == KeihoSistCdConstants.MONITOR_MAX) {
            // 警報識別詳細ＣＤが監視上限のとき
            if (row.getKnUpValue() == null) {
                //２を返す
                retcd = 2;
            } else {
                if (row.getKnUpFlg() == 0) {
                    //２を返す
                    retcd = 2;
                } else {
                    //０（通常を返す）
                    retcd = 0;
                }
            }
        } else if (keihoSistCd == KeihoSistCdConstants.MONITOR_MIN) {
            // 警報識別詳細ＣＤが監視下限のとき
            if (row.getKnDnValue() == null) {
                //２を返す
                retcd = 2;
            } else {
                if (row.getKnDnFlg() == 0) {
                    //２を返す
                    retcd = 2;
                } else {
                    //０（通常を返す）
                    retcd = 0;
                }
            }
        } else if (keihoSistCd == KeihoSistCdConstants.MAINTENANCE_MAX) {
            // 警報識別詳細ＣＤが保全上限のとき
            if (row.getHzUpValue() == null) {
                //２を返す
                retcd = 2;
            } else {
                if (row.getHzUpFlg() == 0) {
                    //２を返す
                    retcd = 2;
                } else {
                    //０（通常を返す）
                    retcd = 0;
                }
            }
        } else if (keihoSistCd == KeihoSistCdConstants.MAINTENANCE_MIN) {
            // 警報識別詳細ＣＤが保全下限のとき
            if (row.getHzDnValue() == null) {
                //２を返す
                retcd = 2;
            } else {
                if (row.getHzDnFlg() == 0) {
                    //２を返す
                    retcd = 2;
                } else {
                    //０（通常を返す）
                    retcd = 0;
                }
            }
        }
        if (MHH.isDebug()) {
            MHH.debug("【しきい値設定値としきい値対象フラグの値を確認します】" + row.toString());

        }
        return retcd;
    }

    /**
     * <p>[概 要] データ反映更新イベント検索処理をします。</p>
     * <p>[詳 細] 特にありません。</p>
     * <p>[備 考] 特にありません。</p>
     * @param  conn データコネクション
     * @param  dbo 検索条件
     * @return 検索結果
     * @throws BusinessComponentException 業務ロジック実行に失敗した場合
     * @throws EscapeBusinessComponentException 業務ロジック実行に失敗した場合
     * @throws SQLException データベースアクセスエラーの場合
     */
    public Collection doEDataSaEvent(DBConnection conn, DataSakuseiBO dbo)
            throws BusinessComponentException, EscapeBusinessComponentException, SQLException {

        AlarmReevaluationInfoGetDAO selectDao =
            new AlarmReevaluationInfoGetDAO(getBusinessComponentContext(), dbo.getUserId());
        // 検索
        return selectDao.select(conn, dbo);

    }
}
/*
 * $Log: DataRefMeasRevBC.java,v $
 * Revision 1.1.1.1  2017/04/26 10:02:11  cvs
 *
 *
 * Revision 1.8  2007/03/05 02:30:42  r-masuko
 * SI修正(CW22-0074SI)
 *
 * Revision 1.7  2007/03/04 08:21:10  r-masuko
 * SI修正(CW22-0074SI)
 *
 * Revision 1.6  2007/03/04 06:38:59  r-masuko
 * SI修正(CW22-0074SI)
 *
 * Revision 1.5  2007/02/26 04:37:31  r-masuko
 * UT Complete（停電）
 *
 * Revision 1.4  2007/02/08 02:30:13  r-masuko
 * CD Complete
 *
 * Revision 1.3  2007/01/29 03:46:25  r-masuko
 * CD Complete
 *
 */