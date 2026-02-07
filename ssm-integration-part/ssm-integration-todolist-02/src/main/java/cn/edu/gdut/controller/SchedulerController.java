package cn.edu.gdut.controller;

import cn.edu.gdut.entity.Schedule;
import cn.edu.gdut.service.SchedulerService;
import cn.edu.gdut.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController  // 这个案例返回的数据都是json，相当于@Controller + @ResponesBody
@RequestMapping("/schedule")
@CrossOrigin  // 解决跨域问题：允许其他源访问controller，浏览器不要拦截
public class SchedulerController {

    @Autowired
    private SchedulerService schedulerService;

    @GetMapping("/{pageSize}/{currentPage}")
    public R page(@PathVariable int pageSize, @PathVariable int currentPage) {
        R r = schedulerService.page(pageSize, currentPage);

        log.info("查询数据为：{}", r);

        return r;
    }

    @DeleteMapping("/{id}")
    public R remove(@PathVariable int id) {
        R r = schedulerService.remove(id);
        return r;
    }

    @PostMapping("")
    public R save(@Validated @RequestBody Schedule schedule, BindingResult bindingResult) {
        // Validated表示需要验证相关的属性，RequestBody代表接收请求体中的数据

        if (bindingResult.hasErrors()) {  // 如果参数有问题，绑定失败
            return R.fail("参数为空，不能保存！");
        }

        R r = schedulerService.save(schedule);
        return r;
    }

    @PutMapping("")
    public R update(@Validated @RequestBody Schedule schedule, BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return R.fail("参数为空，不能修改！");
        }

        R r = schedulerService.update(schedule);
        return r;
    }
}
